package com.example;

/**
 * 翼龙样例 - 复用 Dinosaur 类
 */
public class Demo3 {
    public static void main(String[] args) {
        Dinosaur pterodactyl = new Dinosaur(
            "翼龙", 5, 0.2, "公",
            "侏罗纪晚期", "肉食性", "翼展约7米",
            "拥有皮膜翅膀，是最早能飞行的爬行动物"
        );
        System.out.println(pterodactyl);
    }
}