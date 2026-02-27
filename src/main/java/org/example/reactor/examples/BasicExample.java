package org.example.reactor.examples;

import org.example.reactor.SimpleMono;
import org.example.reactor.SimpleFlux;

/**
 * 基础示例 - 演示 SimpleMono 和 SimpleFlux 的基本用法
 *
 * 这个示例展示了：
 * 1. SimpleMono 的创建和订阅
 * 2. SimpleFlux 的创建和订阅
 * 3. map 和 filter 操作符的使用
 * 4. 链式调用
 */
public class BasicExample {

    public static void main(String[] args) {
        System.out.println("========== SimpleMono 示例 ==========\n");
        monoExamples();

        System.out.println("\n========== SimpleFlux 示例 ==========\n");
        fluxExamples();

        System.out.println("\n========== 操作符链式调用示例 ==========\n");
        operatorChainExamples();
    }

    /**
     * SimpleMono 示例
     */
    private static void monoExamples() {
        // 示例 1: 创建并订阅一个包含单个值的 Mono
        System.out.println("1. 基本的 Mono.just():");
        SimpleMono.just("Hello, Reactor!")
            .subscribe(
                value -> System.out.println("  接收到值: " + value),
                error -> System.err.println("  发生错误: " + error),
                () -> System.out.println("  完成！")
            );

        // 示例 2: 空 Mono
        System.out.println("\n2. 空的 Mono.empty():");
        SimpleMono.empty()
            .subscribe(
                value -> System.out.println("  接收到值: " + value),
                error -> System.err.println("  发生错误: " + error),
                () -> System.out.println("  完成！（没有接收到任何值）")
            );

        // 示例 3: 使用 map 转换值
        System.out.println("\n3. 使用 map 转换值:");
        SimpleMono.just(42)
            .map(num -> "数字是: " + num)
            .subscribe(value -> System.out.println("  " + value));

        // 示例 4: 使用 filter 过滤值
        System.out.println("\n4. 使用 filter 过滤值:");
        System.out.println("  4.1 满足条件的情况:");
        SimpleMono.just(100)
            .filter(num -> num > 50)
            .subscribe(
                value -> System.out.println("    接收到值: " + value),
                error -> System.err.println("    发生错误: " + error),
                () -> System.out.println("    完成！")
            );

        System.out.println("  4.2 不满足条件的情况:");
        SimpleMono.just(30)
            .filter(num -> num > 50)
            .subscribe(
                value -> System.out.println("    接收到值: " + value),
                error -> System.err.println("    发生错误: " + error),
                () -> System.out.println("    完成！（值被过滤掉了）")
            );
    }

    /**
     * SimpleFlux 示例
     */
    private static void fluxExamples() {
        // 示例 1: 创建并订阅一个包含多个值的 Flux
        System.out.println("1. 基本的 Flux.just():");
        SimpleFlux.just(1, 2, 3, 4, 5)
            .subscribe(
                value -> System.out.println("  接收到值: " + value),
                error -> System.err.println("  发生错误: " + error),
                () -> System.out.println("  完成！")
            );

        // 示例 2: 从 Iterable 创建 Flux
        System.out.println("\n2. 从 List 创建 Flux:");
        java.util.List<String> fruits = java.util.Arrays.asList("苹果", "香蕉", "橙子");
        SimpleFlux.fromIterable(fruits)
            .subscribe(value -> System.out.println("  " + value));

        // 示例 3: 空 Flux
        System.out.println("\n3. 空的 Flux.empty():");
        SimpleFlux.empty()
            .subscribe(
                value -> System.out.println("  接收到值: " + value),
                error -> System.err.println("  发生错误: " + error),
                () -> System.out.println("  完成！（没有接收到任何值）")
            );

        // 示例 4: 使用 map 转换每个值
        System.out.println("\n4. 使用 map 转换每个值:");
        SimpleFlux.just(1, 2, 3, 4, 5)
            .map(num -> num * 2)
            .subscribe(value -> System.out.println("  " + value));

        // 示例 5: 使用 filter 过滤值
        System.out.println("\n5. 使用 filter 过滤偶数:");
        SimpleFlux.just(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
            .filter(num -> num % 2 == 0)
            .subscribe(value -> System.out.println("  " + value));
    }

    /**
     * 操作符链式调用示例
     */
    private static void operatorChainExamples() {
        // 示例 1: Mono 的链式调用
        System.out.println("1. Mono 链式调用 (filter -> map):");
        SimpleMono.just(42)
            .filter(num -> num > 40)
            .map(num -> "结果: " + (num * 2))
            .subscribe(
                value -> System.out.println("  " + value),
                error -> System.err.println("  发生错误: " + error),
                () -> System.out.println("  完成！")
            );

        // 示例 2: Flux 的链式调用
        System.out.println("\n2. Flux 链式调用 (filter -> map):");
        SimpleFlux.just(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
            .filter(num -> num % 2 == 0)  // 只保留偶数
            .map(num -> num * num)         // 计算平方
            .subscribe(value -> System.out.println("  " + value));

        // 示例 3: 复杂的链式调用
        System.out.println("\n3. 复杂的 Flux 链式调用:");
        SimpleFlux.just("apple", "banana", "cherry", "date", "elderberry")
            .filter(fruit -> fruit.length() > 5)  // 只保留长度大于5的
            .map(String::toUpperCase)              // 转换为大写
            .map(fruit -> "水果: " + fruit)        // 添加前缀
            .subscribe(
                value -> System.out.println("  " + value),
                error -> System.err.println("  发生错误: " + error),
                () -> System.out.println("  完成！")
            );
    }
}
