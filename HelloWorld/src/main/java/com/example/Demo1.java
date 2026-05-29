package com.example;

/**
 * 恐龙类：封装恐龙的基本属性和行为
 */
class Dinosaur {
    private String name;       // 名称
    private int age;           // 年龄（岁）
    private double weight;     // 体重（吨）
    private String gender;     // 性别
    private String era;        // 时代
    private String diet;       // 食性
    private String length;     // 身长
    private String feature;    // 特点

    public Dinosaur(String name, int age, double weight, String gender,
                    String era, String diet, String length, String feature) {
        this.name = name;
        this.age = age;
        this.weight = weight;
        this.gender = gender;
        this.era = era;
        this.diet = diet;
        this.length = length;
        this.feature = feature;
    }

    @Override
    public String toString() {
        return String.format(
            "=== %s ===\n" +
            "年龄: %d 岁\n" +
            "体重: %.1f 吨\n" +
            "性别: %s\n" +
            "时代: %s\n" +
            "食性: %s\n" +
            "身长: %s\n" +
            "特点: %s",
            name, age, weight, gender, era, diet, length, feature
        );
    }
}

public class Demo1 {
    public static void main(String[] args) {
        Dinosaur trex = new Dinosaur(
            "霸王龙", 8, 11.5, "公",
            "白垩纪晚期", "肉食性", "约12米",
            "强壮的下颚和锋利的牙齿"
        );
        System.out.println(trex);
    }
}
