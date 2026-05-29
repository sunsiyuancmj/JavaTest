package com.example;

/**
 * 三角龙样例 - 复用 Dinosaur 类
 */
public class Demo2 {
    public static void main(String[] args) {
        Dinosaur triceratops = new Dinosaur(
            "三角龙", 10, 8.0, "母",
            "白垩纪晚期", "草食性", "约9米",
            "头部有三只角和巨大的颈盾"
        );
        System.out.println(triceratops);
    }
}