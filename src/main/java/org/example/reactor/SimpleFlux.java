package org.example.reactor;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * SimpleFlux - 简化版的多值发布者
 *
 * Flux 代表一个发布 0 到 N 个元素的响应式流。
 * 它类似于 Java 的 Stream，但支持背压控制和异步处理。
 *
 * 使用场景：
 * - 数据库查询结果集
 * - 文件读取（逐行）
 * - 消息队列消费
 * - 任何返回多个结果的操作
 *
 * @param <T> 发布的数据类型
 */
public abstract class SimpleFlux<T> implements Publisher<T> {

    /**
     * 创建一个发布多个值的 Flux
     *
     * @param values 要发布的值
     * @param <T> 值的类型
     * @return 包含这些值的 Flux
     */
    @SafeVarargs
    public static <T> SimpleFlux<T> just(T... values) {
        return new FluxArray<>(values);
    }

    /**
     * 从可迭代对象创建 Flux
     *
     * @param iterable 可迭代对象
     * @param <T> 元素类型
     * @return 包含这些元素的 Flux
     */
    public static <T> SimpleFlux<T> fromIterable(Iterable<T> iterable) {
        return new FluxIterable<>(iterable);
    }

    /**
     * 创建一个空的 Flux（不发布任何值）
     *
     * @param <T> 类型参数
     * @return 空的 Flux
     */
    public static <T> SimpleFlux<T> empty() {
        return new FluxEmpty<>();
    }

    /**
     * 转换操作符 - 将每个值转换为另一种类型
     *
     * @param mapper 转换函数
     * @param <R> 转换后的类型
     * @return 转换后的 Flux
     */
    public <R> SimpleFlux<R> map(Function<? super T, ? extends R> mapper) {
        return new FluxMap<>(this, mapper);
    }

    /**
     * 过滤操作符 - 根据条件过滤值
     *
     * @param predicate 过滤条件
     * @return 过滤后的 Flux
     */
    public SimpleFlux<T> filter(Predicate<? super T> predicate) {
        return new FluxFilter<>(this, predicate);
    }

    /**
     * 便捷订阅方法 - 只处理数据
     *
     * @param onNext 接收数据的回调
     */
    public void subscribe(Consumer<? super T> onNext) {
        subscribe(onNext, null, null);
    }

    /**
     * 便捷订阅方法 - 处理数据和错误
     *
     * @param onNext 接收数据的回调
     * @param onError 错误处理回调
     */
    public void subscribe(Consumer<? super T> onNext, Consumer<? super Throwable> onError) {
        subscribe(onNext, onError, null);
    }

    /**
     * 便捷订阅方法 - 处理数据、错误和完成
     *
     * @param onNext 接收数据的回调
     * @param onError 错误处理回调
     * @param onComplete 完成回调
     */
    public void subscribe(Consumer<? super T> onNext,
                         Consumer<? super Throwable> onError,
                         Runnable onComplete) {
        subscribe(new Subscriber<T>() {
            @Override
            public void onSubscribe(Subscription subscription) {
                // 自动请求所有数据
                subscription.request(Long.MAX_VALUE);
            }

            @Override
            public void onNext(T item) {
                if (onNext != null) {
                    onNext.accept(item);
                }
            }

            @Override
            public void onError(Throwable throwable) {
                if (onError != null) {
                    onError.accept(throwable);
                } else {
                    throwable.printStackTrace();
                }
            }

            @Override
            public void onComplete() {
                if (onComplete != null) {
                    onComplete.run();
                }
            }
        });
    }

    // ========== 内部实现类 ==========

    /**
     * FluxArray - 从数组发布元素的 Flux 实现
     */
    private static class FluxArray<T> extends SimpleFlux<T> {
        private final T[] array;

        FluxArray(T[] array) {
            this.array = array;
        }

        @Override
        public void subscribe(Subscriber<? super T> subscriber) {
            subscriber.onSubscribe(new ArraySubscription<>(subscriber, array));
        }
    }

    /**
     * FluxIterable - 从可迭代对象发布元素的 Flux 实现
     */
    private static class FluxIterable<T> extends SimpleFlux<T> {
        private final Iterable<T> iterable;

        FluxIterable(Iterable<T> iterable) {
            this.iterable = iterable;
        }

        @Override
        public void subscribe(Subscriber<? super T> subscriber) {
            subscriber.onSubscribe(new IterableSubscription<>(iterable, subscriber));
        }
    }

    /**
     * FluxEmpty - 空 Flux 实现
     */
    private static class FluxEmpty<T> extends SimpleFlux<T> {
        @Override
        public void subscribe(Subscriber<? super T> subscriber) {
            subscriber.onSubscribe(new Subscription() {
                private boolean cancelled = false;
                private boolean completed = false;

                @Override
                public void request(long n) {
                    if (cancelled || completed) {
                        return;
                    }
                    if (n <= 0) {
                        subscriber.onError(new IllegalArgumentException(
                            "request(n) 的参数 n 必须大于 0，实际值: " + n));
                        return;
                    }
                    // 直接完成，不发送任何值
                    completed = true;
                    subscriber.onComplete();
                }

                @Override
                public void cancel() {
                    cancelled = true;
                }
            });
        }
    }

    /**
     * ArraySubscription - 处理数组元素发送的订阅实现
     *
     * 这是背压机制的核心实现：
     * - 维护当前发送的索引
     * - 根据 request(n) 的数量控制发送速度
     * - 支持取消订阅
     */
    private static class ArraySubscription<T> implements Subscription {
        private final Subscriber<? super T> subscriber;
        private final T[] array;
        private int index = 0;
        private boolean cancelled = false;
        private long requested = 0;

        ArraySubscription(Subscriber<? super T> subscriber, T[] array) {
            this.subscriber = subscriber;
            this.array = array;
        }

        @Override
        public void request(long n) {
            if (cancelled) {
                return;
            }
            if (n <= 0) {
                cancelled = true;
                subscriber.onError(new IllegalArgumentException(
                    "request(n) 的参数 n 必须大于 0，实际值: " + n));
                return;
            }

            // 累加请求数量
            requested += n;

            // 发送数据，但不超过请求的数量
            while (index < array.length && requested > 0 && !cancelled) {
                subscriber.onNext(array[index]);
                index++;
                requested--;
            }

            // 如果所有数据都已发送，调用 onComplete
            if (index >= array.length && !cancelled) {
                subscriber.onComplete();
            }
        }

        @Override
        public void cancel() {
            cancelled = true;
        }
    }

    private static class IterableSubscription<T> implements Subscription {

        private final Iterator<T> iterator;
        private final Subscriber<? super T> subscriber;
        private int index = 0;
        private boolean cancelled = false;
        private long requested = 0;

        public IterableSubscription(Iterable<T> iterable, Subscriber<? super T> subscriber) {
            this.iterator = iterable.iterator();
            this.subscriber = subscriber;
        }

        @Override
        public void request(long n) {
            if (n <= 0) {
                subscriber.onError(new RuntimeException("n must > 0"));
            }
            requested += n;
            if (cancelled) {
                return;
            }
            while (requested > 0 && iterator.hasNext() && !cancelled) {
                subscriber.onNext(iterator.next());
                requested--;
            }
            if (!iterator.hasNext() && cancelled) {
                subscriber.onComplete();
            }

        }

        @Override
        public void cancel() {
            cancelled = true;
        }
    }

    /**
     * FluxMap - map 操作符的实现
     */
    private static class FluxMap<T, R> extends SimpleFlux<R> {
        private final Publisher<? extends T> source;
        private final Function<? super T, ? extends R> mapper;

        FluxMap(Publisher<? extends T> source, Function<? super T, ? extends R> mapper) {
            this.source = source;
            this.mapper = mapper;
        }

        @Override
        public void subscribe(Subscriber<? super R> subscriber) {
            source.subscribe(new Subscriber<T>() {
                @Override
                public void onSubscribe(Subscription subscription) {
                    subscriber.onSubscribe(subscription);
                }

                @Override
                public void onNext(T item) {
                    try {
                        R mapped = mapper.apply(item);
                        subscriber.onNext(mapped);
                    } catch (Exception e) {
                        subscriber.onError(e);
                    }
                }

                @Override
                public void onError(Throwable throwable) {
                    subscriber.onError(throwable);
                }

                @Override
                public void onComplete() {
                    subscriber.onComplete();
                }
            });
        }
    }

    /**
     * FluxFilter - filter 操作符的实现
     */
    private static class FluxFilter<T> extends SimpleFlux<T> {
        private final Publisher<? extends T> source;
        private final Predicate<? super T> predicate;

        FluxFilter(Publisher<? extends T> source, Predicate<? super T> predicate) {
            this.source = source;
            this.predicate = predicate;
        }

        @Override
        public void subscribe(Subscriber<? super T> subscriber) {
            source.subscribe(new Subscriber<T>() {
                @Override
                public void onSubscribe(Subscription subscription) {
                    subscriber.onSubscribe(subscription);
                }

                @Override
                public void onNext(T item) {
                    try {
                        if (predicate.test(item)) {
                            subscriber.onNext(item);
                        }
                        // 如果不满足条件，跳过该值
                    } catch (Exception e) {
                        subscriber.onError(e);
                    }
                }

                @Override
                public void onError(Throwable throwable) {
                    subscriber.onError(throwable);
                }

                @Override
                public void onComplete() {
                    subscriber.onComplete();
                }
            });
        }
    }
}
