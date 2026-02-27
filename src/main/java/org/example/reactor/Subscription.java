package org.example.reactor;

/**
 * 订阅关系接口 - 连接 Publisher 和 Subscriber 的桥梁
 *
 * Subscription 代表了 Publisher 和 Subscriber 之间的订阅关系。
 * 它是实现背压（Backpressure）机制的关键，让 Subscriber 能够控制数据流速。
 *
 * 核心作用：
 * 1. 背压控制：通过 request(n) 让消费者控制接收数据的速度
 * 2. 资源管理：通过 cancel() 允许消费者取消订阅，释放资源
 *
 * 背压机制示例：
 * <pre>
 * // Subscriber 控制流速
 * subscription.request(1);  // 只请求 1 个元素
 * // 处理完后再请求下一个
 * subscription.request(1);
 * </pre>
 */
public interface Subscription {

    /**
     * 请求数据
     *
     * Subscriber 通过此方法告诉 Publisher 它准备接收多少个数据项。
     * 这是背压机制的核心，让消费者能够控制生产者的速度。
     *
     * 规范要求：
     * - n 必须大于 0，否则应该调用 subscriber.onError()
     * - 多次调用 request(n) 时，请求数量累加
     * - Publisher 发送的数据数量不能超过请求的总数
     * - 如果 n = Long.MAX_VALUE，表示无限制请求（类似传统的 push 模式）
     *
     * 使用场景：
     * - request(1): 逐个处理，最大背压控制
     * - request(10): 批量处理，平衡性能和内存
     * - request(Long.MAX_VALUE): 无限制，适合快速消费场景
     *
     * @param n 请求的数据项数量，必须 > 0
     */
    void request(long n);

    /**
     * 取消订阅
     *
     * Subscriber 通过此方法通知 Publisher 不再需要数据。
     * 调用后，Publisher 应该停止发送数据并清理相关资源。
     *
     * 规范要求：
     * - 调用后，Publisher 不应再调用 subscriber 的任何方法
     * - 此方法应该是幂等的（多次调用效果相同）
     * - 即使在 onComplete() 或 onError() 之后调用也应该是安全的
     *
     * 使用场景：
     * - 消费者不再需要数据
     * - 发生错误需要提前终止
     * - 资源清理
     */
    void cancel();
}
