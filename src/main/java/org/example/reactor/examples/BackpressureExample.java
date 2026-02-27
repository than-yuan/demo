package org.example.reactor.examples;

import org.example.reactor.SimpleFlux;
import org.example.reactor.Subscriber;
import org.example.reactor.Subscription;

/**
 * 背压示例 - 演示背压（Backpressure）机制
 *
 * 背压是响应式流的核心特性，它允许消费者控制生产者的速度。
 * 这个示例展示了：
 * 1. 手动控制 request(n) 来控制数据流速
 * 2. 逐个请求数据
 * 3. 批量请求数据
 * 4. 取消订阅
 */
public class BackpressureExample {

    public static void main(String[] args) {
        System.out.println("========== 背压机制示例 ==========\n");

//        example1_RequestOne();
        example2_RequestBatch();
//        example3_RequestUnbounded();
//        example4_CancelSubscription();
    }

    /**
     * 示例 1: 逐个请求数据
     *
     * 这是最严格的背压控制方式，每次只请求一个元素。
     * 这样可以确保消费者不会被过多的数据压垮。
     */
    private static void example1_RequestOne() {
        System.out.println("1. 逐个请求数据 (request(1)):");
        System.out.println("   模拟慢速消费者，每次只处理一个元素\n");

        SimpleFlux.just(1, 2, 3, 4, 5)
            .subscribe(new Subscriber<Integer>() {
                private Subscription subscription;
                private int count = 0;

                @Override
                public void onSubscribe(Subscription subscription) {
                    this.subscription = subscription;
                    System.out.println("   订阅建立，开始请求第一个元素");
                    // 只请求第一个元素
                    subscription.request(1);
                }

                @Override
                public void onNext(Integer item) {
                    count++;
                    System.out.println("   接收到第 " + count + " 个元素: " + item);
                    System.out.println("   处理中...");

                    // 模拟处理时间
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }

                    System.out.println("   处理完成，请求下一个元素\n");
                    // 处理完后再请求下一个
                    subscription.request(1);
                }

                @Override
                public void onError(Throwable throwable) {
                    System.err.println("   发生错误: " + throwable.getMessage());
                }

                @Override
                public void onComplete() {
                    System.out.println("   所有元素处理完成！\n");
                }
            });
    }

    /**
     * 示例 2: 批量请求数据
     *
     * 每次请求多个元素，平衡性能和内存使用。
     * 这是实际应用中常见的方式。
     */
    private static void example2_RequestBatch() {
        System.out.println("2. 批量请求数据 (request(3)):");
        System.out.println("   每次请求 3 个元素\n");

        SimpleFlux.just(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
            .subscribe(new Subscriber<Integer>() {
                private Subscription subscription;
                private int count = 0;
                private final int batchSize = 3;

                @Override
                public void onSubscribe(Subscription subscription) {
                    this.subscription = subscription;
                    System.out.println("   订阅建立，请求前 " + batchSize + " 个元素");
                    subscription.request(batchSize);
                }

                @Override
                public void onNext(Integer item) {
                    count++;
                    System.out.println("   接收到元素 #" + count + ": " + item);

                    // 每处理完一批，请求下一批
                    if (count % batchSize == 0) {
                        System.out.println("   已处理 " + count + " 个元素，请求下一批\n");
                        subscription.request(batchSize);
                    }
                }

                @Override
                public void onError(Throwable throwable) {
                    System.err.println("   发生错误: " + throwable.getMessage());
                }

                @Override
                public void onComplete() {
                    System.out.println("   所有元素处理完成！总共处理了 " + count + " 个元素\n");
                }
            });
    }

    /**
     * 示例 3: 无限制请求
     *
     * 使用 Long.MAX_VALUE 表示无限制请求所有数据。
     * 这类似于传统的 push 模式，没有背压控制。
     */
    private static void example3_RequestUnbounded() {
        System.out.println("3. 无限制请求 (request(Long.MAX_VALUE)):");
        System.out.println("   一次性请求所有数据\n");

        SimpleFlux.just(1, 2, 3, 4, 5)
            .subscribe(new Subscriber<Integer>() {
                private int count = 0;

                @Override
                public void onSubscribe(Subscription subscription) {
                    System.out.println("   订阅建立，请求所有数据");
                    // 请求所有数据
                    subscription.request(Long.MAX_VALUE);
                }

                @Override
                public void onNext(Integer item) {
                    count++;
                    System.out.println("   接收到元素 #" + count + ": " + item);
                }

                @Override
                public void onError(Throwable throwable) {
                    System.err.println("   发生错误: " + throwable.getMessage());
                }

                @Override
                public void onComplete() {
                    System.out.println("   所有元素处理完成！\n");
                }
            });
    }

    /**
     * 示例 4: 取消订阅
     *
     * 演示如何在处理过程中取消订阅。
     * 这对于资源清理和提前终止很重要。
     */
    private static void example4_CancelSubscription() {
        System.out.println("4. 取消订阅 (cancel()):");
        System.out.println("   处理 3 个元素后取消订阅\n");

        SimpleFlux.just(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
            .subscribe(new Subscriber<Integer>() {
                private Subscription subscription;
                private int count = 0;
                private final int maxCount = 3;

                @Override
                public void onSubscribe(Subscription subscription) {
                    this.subscription = subscription;
                    System.out.println("   订阅建立，请求所有数据");
                    subscription.request(Long.MAX_VALUE);
                }

                @Override
                public void onNext(Integer item) {
                    count++;
                    System.out.println("   接收到元素 #" + count + ": " + item);

                    // 处理 3 个元素后取消订阅
                    if (count >= maxCount) {
                        System.out.println("   已处理 " + maxCount + " 个元素，取消订阅");
                        subscription.cancel();
                        System.out.println("   订阅已取消，不会再接收更多数据\n");
                    }
                }

                @Override
                public void onError(Throwable throwable) {
                    System.err.println("   发生错误: " + throwable.getMessage());
                }

                @Override
                public void onComplete() {
                    System.out.println("   完成！（注意：由于取消了订阅，这个方法不会被调用）");
                }
            });

        System.out.println("\n========== 背压机制总结 ==========");
        System.out.println("背压（Backpressure）的核心思想：");
        System.out.println("1. 消费者通过 request(n) 主动控制接收数据的速度");
        System.out.println("2. 生产者不能发送超过请求数量的数据");
        System.out.println("3. 这样可以防止快速生产者压垮慢速消费者");
        System.out.println("4. 消费者可以随时通过 cancel() 取消订阅");
        System.out.println("\n使用场景：");
        System.out.println("- request(1): 逐个处理，最大背压控制");
        System.out.println("- request(n): 批量处理，平衡性能和内存");
        System.out.println("- request(Long.MAX_VALUE): 无限制，适合快速消费");
    }
}
