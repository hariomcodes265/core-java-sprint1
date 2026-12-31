package com.placementadda.day05;

public class PythonTeacher extends Teacher {

    public PythonTeacher(String name, String email,
                         double basePay) {

        super(name, email, "P-101", basePay);
    }

    @Override
    public String getRole() {
        return "Python Teacher";
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + 10000;
    }

    @Override
    public void conductSession() {
        introduce();
        System.out.println("Building ML pipeline in FastAPI");
    }
}