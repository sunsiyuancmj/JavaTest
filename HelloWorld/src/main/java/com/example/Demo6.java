package com.example;

import java.util.Scanner;

public class Demo6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("请输入秒数：");
        int seconds = scanner.nextInt();

        int hours = seconds / 3600;
        int minutes = (seconds % 3600) / 60;
        int secs = seconds % 60;

        System.out.println("转换结果：");
        System.out.println("小时=" + hours + "，分钟=" + minutes + "，秒=" + secs);

        scanner.close();
    }
}
