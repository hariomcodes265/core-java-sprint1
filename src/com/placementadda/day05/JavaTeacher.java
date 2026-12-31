package com.placementadda.day05;
public class JavaTeacher extends Teacher {
    public JavaTeacher(String name, String email,
                       double basePay) {
        super(name, email, "J-101", basePay);
    }

    @Override
    public String getRole() {
        return "Java Teacher";
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + 12000;
    }

    @Override
    public void conductSession() {
        introduce();
        System.out.println("Live coding Java 21 & Spring Boot");
    }
}