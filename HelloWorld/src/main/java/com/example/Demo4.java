package com.example;

import java.util.Scanner;

public class Demo4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //接收键盘数据
        System.out.println("请输入一个整数：");
        int num = sc.nextInt();
        System.out.println("您输入的整数是：" + num);
        sc.close();
    }
}
