# 手写简化版 Reactor 学习计划

## 目标
从零手写一个简化版的 Reactor 框架，帮助理解响应式编程的核心原理，不依赖官方 Reactor Core 库。

## 背景信息
- 项目路径: `/Users/g7/Yuan/selfProject/java/demo`
- Java 版本: JDK 1.8
- 构建工具: Maven
- 包路径: `org.example.reactor`（已存在空目录）

## 核心概念

### 1. 响应式流规范（Reactive Streams Specification）
Reactor 基于 Java 9 引入的响应式流规范，包含 4 个核心接口：
- **Publisher<T>**: 发布者，数据源
- **Subscriber<T>**: 订阅者，数据消费者
- **Subscription**: 订阅关系，控制数据流
- **Processor<T,R>**: 既是发布者也是订阅者（本次不实现）

### 2. 核心流程
```
1. Subscriber 调用 Publisher.subscribe(subscriber)
2. Publisher 创建 Subscription 并调用 subscriber.onSubscribe(subscription)
3. Subscriber 通过 subscription.request(n) 请求数据（背压控制）
4. Publisher 通过 subscriber.onNext(data) 发送数据
5. 完成时调用 subscriber.onComplete() 或出错时调用 subscriber.onError(throwable)
```

## 实现计划

### 阶段 1: 定义核心接口

#### 文件: `src/main/java/org/example/reactor/Publisher.java`
```java
@FunctionalInterface
public interface Publisher<T> {
    void subscribe(Subscriber<? super T> subscriber);
}
```

#### 文件: `src/main/java/org/example/reactor/Subscriber.java`
```java
public interface Subscriber<T> {
    void onSubscribe(Subscription subscription);
    void onNext(T item);
    void onError(Throwable throwable);
    void onComplete();
}
```

#### 文件: `src/main/java/org/example/reactor/Subscription.java`
```java
public interface Subscription {
    void request(long n);  // 请求 n 个元素
    void cancel();         // 取消订阅
}
```

### 阶段 2: 实现 SimpleMono（单值发布者）

#### 文件: `src/main/java/org/example/reactor/SimpleMono.java`
- 只发布一个值或为空
- 实现 `just(T value)` 静态工厂方法
- 实现 `empty()` 静态工厂方法
- 实现 `subscribe(Subscriber)` 方法
- 内部实现 `MonoSubscription` 类处理订阅逻辑

**关键点**:
- 当 subscriber 请求数据时，立即发送值并完成
- 处理取消订阅的情况

### 阶段 3: 实现 SimpleFlux（多值发布者）

#### 文件: `src/main/java/org/example/reactor/SimpleFlux.java`
- 可以发布 0 到 N 个值
- 实现 `just(T... values)` 静态工厂方法
- 实现 `fromIterable(Iterable<T>)` 静态工厂方法
- 实现 `empty()` 静态工厂方法
- 实现 `subscribe(Subscriber)` 方法
- 内部实现 `FluxSubscription` 类处理订阅逻辑

**关键点**:
- 支持背压：根据 request(n) 的数量发送数据
- 维护发送索引，避免一次性发送所有数据

### 阶段 4: 添加基本操作符

#### 在 SimpleMono 中添加:
- `map(Function<T, R>)`: 转换值
- `filter(Predicate<T>)`: 过滤值

#### 在 SimpleFlux 中添加:
- `map(Function<T, R>)`: 转换每个值
- `filter(Predicate<T>)`: 过滤值

**实现方式**:
- 创建新的 Publisher 包装原 Publisher
- 在 onNext 中应用转换/过滤逻辑
- 保持订阅链的完整性

### 阶段 5: 创建便捷的订阅方法

#### 在 SimpleMono 和 SimpleFlux 中添加:
```java
void subscribe(Consumer<T> onNext)
void subscribe(Consumer<T> onNext, Consumer<Throwable> onError)
void subscribe(Consumer<T> onNext, Consumer<Throwable> onError, Runnable onComplete)
```

这些方法内部创建简单的 Subscriber 实现。

### 阶段 6: 创建示例代码

#### 文件: `src/main/java/org/example/reactor/examples/BasicExample.java`
演示基本用法：
- SimpleMono 的创建和订阅
- SimpleFlux 的创建和订阅
- map 和 filter 操作符的使用
- 背压控制的演示

#### 文件: `src/main/java/org/example/reactor/examples/BackpressureExample.java`
演示背压机制：
- 手动控制 request(n)
- 展示数据流控制

## 文件清单

需要创建的文件：
1. `src/main/java/org/example/reactor/Publisher.java` - 发布者接口
2. `src/main/java/org/example/reactor/Subscriber.java` - 订阅者接口
3. `src/main/java/org/example/reactor/Subscription.java` - 订阅关系接口
4. `src/main/java/org/example/reactor/SimpleMono.java` - 单值发布者实现
5. `src/main/java/org/example/reactor/SimpleFlux.java` - 多值发布者实现
6. `src/main/java/org/example/reactor/examples/BasicExample.java` - 基础示例
7. `src/main/java/org/example/reactor/examples/BackpressureExample.java` - 背压示例

## 验证方式

1. 编译项目：
   ```bash
   mvn clean compile
   ```

2. 运行基础示例：
   ```bash
   mvn exec:java -Dexec.mainClass="org.example.reactor.examples.BasicExample"
   ```

3. 运行背压示例：
   ```bash
   mvn exec:java -Dexec.mainClass="org.example.reactor.examples.BackpressureExample"
   ```

4. 预期输出应该展示：
   - SimpleMono 发送单个值
   - SimpleFlux 发送多个值
   - map/filter 操作符正确转换数据
   - 背压控制正确限制数据流

## 学习要点

通过这个简化实现，你将理解：
1. **发布-订阅模式**: Publisher 和 Subscriber 如何协作
2. **背压机制**: 通过 request(n) 控制数据流速，防止消费者被压垮
3. **操作符链**: 如何通过包装 Publisher 实现数据转换
4. **异步边界**: 虽然这个简化版是同步的，但理解了这些概念后，异步版本只是执行时机的变化

## 与官方 Reactor 的区别

这个简化版：
- ✅ 实现了核心的响应式流规范
- ✅ 展示了背压控制机制
- ✅ 实现了基本的操作符
- ❌ 不支持异步执行（官方版本支持多种调度器）
- ❌ 不支持复杂的操作符组合
- ❌ 没有性能优化和内存管理
- ❌ 没有完整的错误处理和资源清理

学完这个简化版后，再学习官方 Reactor 会更容易理解其高级特性。

---

## 执行状态跟踪

### 当前进度
- [x] 阶段 1: 定义核心接口 (3/3) ✅
  - [x] Publisher.java
  - [x] Subscriber.java
  - [x] Subscription.java
- [x] 阶段 2: 实现 SimpleMono (1/1) ✅
- [x] 阶段 3: 实现 SimpleFlux (1/1) ✅
- [x] 阶段 4: 添加基本操作符 (2/2) ✅
- [x] 阶段 5: 创建便捷订阅方法 (2/2) ✅
- [x] 阶段 6: 创建示例代码 (2/2) ✅

**所有代码已完成！** 等待用户验证运行。

### 执行日志

#### 2026-01-15 - 项目初始化
- ✅ 探索项目结构
- ✅ 确认学习方向：从零手写简化版 Reactor
- ✅ 创建学习计划文档

#### 2026-01-15 - 核心实现完成
- ✅ 创建 Publisher 接口 (src/main/java/org/example/reactor/Publisher.java)
- ✅ 创建 Subscriber 接口 (src/main/java/org/example/reactor/Subscriber.java)
- ✅ 创建 Subscription 接口 (src/main/java/org/example/reactor/Subscription.java)
- ✅ 实现 SimpleMono 类，包含：
  - MonoJust: 发布单个值
  - MonoEmpty: 空 Mono
  - MonoMap: map 操作符
  - MonoFilter: filter 操作符
  - 便捷订阅方法
- ✅ 实现 SimpleFlux 类，包含：
  - FluxArray: 从数组发布
  - FluxIterable: 从 Iterable 发布
  - FluxEmpty: 空 Flux
  - ArraySubscription: 背压控制的核心实现
  - FluxMap: map 操作符
  - FluxFilter: filter 操作符
  - 便捷订阅方法
- ✅ 创建 BasicExample.java - 演示基本用法
- ✅ 创建 BackpressureExample.java - 演示背压机制

#### 已创建的文件列表
1. `src/main/java/org/example/reactor/Publisher.java`
2. `src/main/java/org/example/reactor/Subscriber.java`
3. `src/main/java/org/example/reactor/Subscription.java`
4. `src/main/java/org/example/reactor/SimpleMono.java`
5. `src/main/java/org/example/reactor/SimpleFlux.java`
6. `src/main/java/org/example/reactor/examples/BasicExample.java`
7. `src/main/java/org/example/reactor/examples/BackpressureExample.java`

---

## 重要知识点记录

### 1. 响应式流的四个核心接口关系

```
┌─────────────┐
│  Publisher  │ ──────┐
└─────────────┘       │
                      │ subscribe()
                      ▼
                ┌─────────────┐
                │ Subscriber  │
                └─────────────┘
                      │
                      │ onSubscribe()
                      ▼
                ┌──────────────┐
                │ Subscription │
                └──────────────┘
                      │
                      ├─ request(n)  ──▶ 请求数据
                      └─ cancel()    ──▶ 取消订阅
```

### 2. 背压（Backpressure）机制

**问题**: 如果生产者（Publisher）生产数据的速度快于消费者（Subscriber）消费的速度，会导致：
- 内存溢出
- 系统崩溃
- 数据丢失

**解决方案**: 通过 `Subscription.request(n)` 让消费者主动控制数据流速

```java
// 消费者控制流速
subscription.request(1);  // 只请求 1 个元素
// 处理完后再请求下一个
subscription.request(1);
```

### 3. 响应式流的生命周期

```
1. 订阅阶段
   subscriber.subscribe(publisher)
   ↓
   publisher 创建 subscription
   ↓
   subscriber.onSubscribe(subscription)

2. 数据传输阶段
   subscriber.request(n)
   ↓
   publisher.onNext(data) × n

3. 完成阶段
   成功: subscriber.onComplete()
   失败: subscriber.onError(throwable)
```

### 4. Mono vs Flux

| 特性 | Mono | Flux |
|------|------|------|
| 元素数量 | 0 或 1 | 0 到 N |
| 使用场景 | HTTP 请求、数据库单条查询 | 数据流、集合处理 |
| 类比 | Optional / CompletableFuture | Stream / List |

### 5. 操作符的实现原理

操作符通过**装饰器模式**实现：

```java
// map 操作符
SimpleMono<Integer> mono = SimpleMono.just(5);
SimpleMono<String> mapped = mono.map(i -> "Value: " + i);

// 实际上创建了一个新的 Publisher，包装了原来的 Publisher
// 在 onNext 时应用转换函数
```

### 6. 同步 vs 异步

**本实现（同步）**:
- subscribe() 调用后立即执行
- 数据在当前线程中传递
- 简单易懂，适合学习

**官方 Reactor（异步）**:
- 支持多种调度器（Schedulers）
- 数据可以在不同线程中传递
- 更高的并发性能

### 7. 关键设计模式

1. **观察者模式**: Publisher-Subscriber 关系
2. **装饰器模式**: 操作符链式调用
3. **工厂模式**: just(), empty(), fromIterable() 等静态方法
4. **策略模式**: 不同的 Subscription 实现不同的数据发送策略

---

## 常见问题 FAQ

### Q1: 为什么需要 Subscription 接口？
A: Subscription 是 Publisher 和 Subscriber 之间的桥梁，它：
- 让 Subscriber 控制数据流速（背压）
- 提供取消订阅的能力
- 解耦 Publisher 和 Subscriber

### Q2: request(n) 中的 n 应该设置为多少？
A: 取决于场景：
- `request(1)`: 逐个处理，最大背压控制
- `request(Long.MAX_VALUE)`: 无限制，类似传统的 push 模式
- `request(10)`: 批量处理，平衡性能和内存

### Q3: 为什么不直接用 Java Stream？
A:
- Stream 是同步的、拉取式的（pull-based）
- Reactor 支持异步、推送式（push-based）
- Reactor 有背压控制，Stream 没有
- Reactor 更适合 I/O 密集型任务

### Q4: onComplete() 和 onError() 的区别？
A:
- `onComplete()`: 正常完成，所有数据已发送
- `onError(throwable)`: 异常终止，携带错误信息
- 两者互斥，只会调用其中一个
- 调用后不能再发送数据

---

## 下一步学习建议

完成本简化版后，可以继续学习：

1. **官方 Reactor Core**
   - 异步调度器（Schedulers）
   - 更多操作符（flatMap, zip, merge 等）
   - 错误处理策略
   - 热流 vs 冷流

2. **实际应用**
   - Spring WebFlux（响应式 Web 框架）
   - R2DBC（响应式数据库访问）
   - Reactive Kafka/RabbitMQ

3. **性能优化**
   - 操作符融合（Operator Fusion）
   - 内存管理
   - 线程模型
