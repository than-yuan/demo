package org.example.reactor;

/**
 * 发布者接口 - 响应式流的数据源
 *
 * Publisher 是响应式流规范的核心接口之一，代表一个可以发布数据的源。
 * 它遵循发布-订阅模式，允许 Subscriber 订阅并接收数据。
 *
 * @param <T> 发布的数据类型
 */
@FunctionalInterface
public interface Publisher<T> {

    /**
     * 订阅此发布者
     *
     * 当 Subscriber 调用此方法时，会触发以下流程：
     * 1. Publisher 创建一个 Subscription 对象
     * 2. 调用 subscriber.onSubscribe(subscription)
     * 3. Subscriber 通过 subscription.request(n) 请求数据
     * 4. Publisher 通过 subscriber.onNext(data) 发送数据
     * 5. 完成时调用 subscriber.onComplete() 或出错时调用 subscriber.onError()
     *
     * @param subscriber 订阅者，不能为 null
     */
    void subscribe(Subscriber<? super T> subscriber);
}
