package org.example.reactor;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * SimpleMono - 简化版的单值发布者
 *
 * Mono 代表一个发布 0 或 1 个元素的响应式流。
 * 它类似于 Java 的 Optional 或 CompletableFuture，但遵循响应式流规范。
 *
 * 使用场景：
 * - HTTP 请求（返回单个响应）
 * - 数据库单条查询
 * - 任何返回单个结果的异步操作
 *
 * @param <T> 发布的数据类型
 */
public abstract class SimpleMono<T> implements Publisher<T> {

    /**
     * 创建一个发布单个值的 Mono
     *
     * @param value 要发布的值
     * @param <T> 值的类型
     * @return 包含该值的 Mono
     */
    public static <T> SimpleMono<T> just(T value) {
        return new MonoJust<>(value);
    }

    /**
     * 创建一个空的 Mono（不发布任何值）
     *
     * @param <T> 类型参数
     * @return 空的 Mono
     */
    public static <T> SimpleMono<T> empty() {
        return new MonoEmpty<>();
    }

    /**
     * 转换操作符 - 将值转换为另一种类型
     *
     * 使用装饰器模式，创建一个新的 Mono 包装当前 Mono，
     * 在 onNext 时应用转换函数。
     *
     * @param mapper 转换函数
     * @param <R> 转换后的类型
     * @return 转换后的 Mono
     */
    public <R> SimpleMono<R> map(Function<? super T, ? extends R> mapper) {
        return new MonoMap<>(this, mapper);
    }

    /**
     * 过滤操作符 - 根据条件过滤值
     *
     * 如果值满足条件，则发布该值；否则表现为空 Mono。
     *
     * @param predicate 过滤条件
     * @return 过滤后的 Mono
     */
    public SimpleMono<T> filter(Predicate<? super T> predicate) {
        return new MonoFilter<>(this, predicate);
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
     * MonoJust - 发布单个值的 Mono 实现
     */
    private static class MonoJust<T> extends SimpleMono<T> {
        private final T value;

        MonoJust(T value) {
            this.value = value;
        }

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
                    // 发送值并完成
                    completed = true;
                    subscriber.onNext(value);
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
     * MonoEmpty - 空 Mono 实现
     */
    private static class MonoEmpty<T> extends SimpleMono<T> {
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
     * MonoMap - map 操作符的实现
     */
    private static class MonoMap<T, R> extends SimpleMono<R> {
        private final Publisher<? extends T> source;
        private final Function<? super T, ? extends R> mapper;

        MonoMap(Publisher<? extends T> source, Function<? super T, ? extends R> mapper) {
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
     * MonoFilter - filter 操作符的实现
     */
    private static class MonoFilter<T> extends SimpleMono<T> {
        private final Publisher<? extends T> source;
        private final Predicate<? super T> predicate;

        MonoFilter(Publisher<? extends T> source, Predicate<? super T> predicate) {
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
                        // 如果不满足条件，不发送值，直接完成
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
