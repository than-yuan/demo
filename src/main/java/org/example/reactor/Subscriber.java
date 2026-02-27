package org.example.reactor;

/**
 * 订阅者接口 - 响应式流的数据消费者
 *
 * Subscriber 接收来自 Publisher 的数据，并定义了四个关键的回调方法。
 * 这些方法按照特定的顺序被调用，形成了响应式流的生命周期。
 *
 * 生命周期：
 * 1. onSubscribe() - 订阅建立时调用（只调用一次）
 * 2. onNext() - 接收数据时调用（可调用 0 到 N 次）
 * 3. onComplete() 或 onError() - 流结束时调用（只调用其中一个，且只调用一次）
 *
 * @param <T> 接收的数据类型
 */
public interface Subscriber<T> {

    /**
     * 订阅建立时的回调
     *
     * 这是 Subscriber 接收到的第一个回调，在此方法中：
     * - Subscriber 保存 Subscription 引用
     * - 通过 subscription.request(n) 请求数据（背压控制）
     *
     * 规范要求：
     * - 此方法必须在任何其他方法之前被调用
     * - 对于同一个 Subscriber，此方法只能被调用一次
     *
     * @param subscription 订阅关系对象，用于请求数据和取消订阅
     */
    void onSubscribe(Subscription subscription);

    /**
     * 接收数据时的回调
     *
     * Publisher 通过此方法向 Subscriber 发送数据。
     * 每次调用传递一个数据项。
     *
     * 规范要求：
     * - 只有在 Subscriber 通过 subscription.request(n) 请求后才能调用
     * - 调用次数不能超过请求的数量
     * - 在 onComplete() 或 onError() 之后不能再调用
     *
     * @param item 接收到的数据项
     */
    void onNext(T item);

    /**
     * 发生错误时的回调
     *
     * 当 Publisher 或处理过程中发生错误时调用。
     * 调用此方法后，流终止，不会再有任何回调。
     *
     * 规范要求：
     * - 与 onComplete() 互斥，只能调用其中一个
     * - 调用后流终止，不能再调用 onNext()
     * - 对于同一个 Subscriber，只能被调用一次
     *
     * @param throwable 错误信息
     */
    void onError(Throwable throwable);

    /**
     * 流正常完成时的回调
     *
     * 当 Publisher 成功发送完所有数据后调用。
     * 调用此方法后，流终止，不会再有任何回调。
     *
     * 规范要求：
     * - 与 onError() 互斥，只能调用其中一个
     * - 调用后流终止，不能再调用 onNext()
     * - 对于同一个 Subscriber，只能被调用一次
     */
    void onComplete();
}
