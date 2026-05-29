package com.example;

import java.util.Scanner;

/**
 * 个人BMI（身体质量指数）计算器
 * BMI = 体重(kg) / 身高(m)²
 */
public class BmiCalculator {

    /**
     * BMI 分类标准（中国标准）
     */
    public enum BmiCategory {
        UNDERWEIGHT("偏瘦", "体重偏低，建议适当增加营养摄入"),
        NORMAL("正常", "体重在健康范围内，继续保持"),
        OVERWEIGHT("偏胖", "体重偏高，建议适当控制饮食并增加运动"),
        OBESE("肥胖", "体重过高，建议咨询医生制定健康计划");

        private final String label;
        private final String advice;

        BmiCategory(String label, String advice) {
            this.label = label;
            this.advice = advice;
        }

        public String getLabel() {
            return label;
        }

        public String getAdvice() {
            return advice;
        }
    }

    /**
     * 计算BMI值
     * @param weightKg 体重（千克）
     * @param heightCm 身高（厘米）
     * @return BMI值（保留一位小数）
     * @throws IllegalArgumentException 当输入值不合法时
     */
    public static double calculateBmi(double weightKg, double heightCm) {
        if (weightKg <= 0 || weightKg > 500) {
            throw new IllegalArgumentException("体重必须在 0~500 kg 之间，当前值: " + weightKg);
        }
        if (heightCm <= 0 || heightCm > 300) {
            throw new IllegalArgumentException("身高必须在 0~300 cm 之间，当前值: " + heightCm);
        }
        double heightM = heightCm / 100.0;
        double bmi = weightKg / (heightM * heightM);
        return Math.round(bmi * 10.0) / 10.0;
    }

    /**
     * 根据BMI值判断分类（中国标准）
     * @param bmi BMI值
     * @return BMI分类
     */
    public static BmiCategory classify(double bmi) {
        if (bmi < 18.5) {
            return BmiCategory.UNDERWEIGHT;
        } else if (bmi < 24.0) {
            return BmiCategory.NORMAL;
        } else if (bmi < 28.0) {
            return BmiCategory.OVERWEIGHT;
        } else {
            return BmiCategory.OBESE;
        }
    }

    /**
     * 显示BMI分析报告
     * @param weightKg 体重（千克）
     * @param heightCm 身高（厘米）
     */
    public static void displayReport(double weightKg, double heightCm) {
        double bmi = calculateBmi(weightKg, heightCm);
        BmiCategory category = classify(bmi);

        System.out.println("========== BMI 健康报告 ==========");
        System.out.printf("体重: %.1f kg%n", weightKg);
        System.out.printf("身高: %.1f cm%n", heightCm);
        System.out.printf("BMI:  %.1f%n", bmi);
        System.out.printf("分类: %s%n", category.getLabel());
        System.out.printf("建议: %s%n", category.getAdvice());
        System.out.println("==================================");
        System.out.println("参考标准（中国）:");
        System.out.println("  偏瘦:    BMI < 18.5");
        System.out.println("  正常:   18.5 ≤ BMI < 24.0");
        System.out.println("  偏胖:   24.0 ≤ BMI < 28.0");
        System.out.println("  肥胖:   BMI ≥ 28.0");
        System.out.println("==================================");
    }

    /**
     * 交互式主方法：从控制台读取身高体重并计算BMI
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("===== 个人BMI计算器 =====");

        System.out.print("请输入您的身高(cm): ");
        double height = scanner.nextDouble();

        System.out.print("请输入您的体重(kg): ");
        double weight = scanner.nextDouble();

        System.out.println();

        try {
            displayReport(weight, height);
        } catch (IllegalArgumentException e) {
            System.err.println("输入错误: " + e.getMessage());
        }

        scanner.close();
    }
}