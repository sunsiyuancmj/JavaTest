package com.example;
import java.util.Scanner;

public class Demo5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("请输入一个三位数：");
        int num = scanner.nextInt();

        // 方式一：算术运算拆分
        int hundreds = num / 100;         // 百位
        int tens = num / 10 % 10;         // 十位
        int ones = num % 10;              // 个位

        System.out.println("【算术运算】");
        System.out.println("百位：" + hundreds);
        System.out.println("十位：" + tens);
        System.out.println("个位：" + ones);

        // 方式二：转字符串，按位取字符拆分
        String str = String.valueOf(num);
        int h2 = str.charAt(0) - '0';    // 百位字符转数字
        int t2 = str.charAt(1) - '0';    // 十位字符转数字
        int o2 = str.charAt(2) - '0';    // 个位字符转数字

        System.out.println("【字符串拆分】");
        System.out.println("百位：" + h2);
        System.out.println("十位：" + t2);
        System.out.println("个位：" + o2);

        scanner.close();
    }
}