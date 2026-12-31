package com.placementadda.day05;

public class Teacher extends Person {

    protected String empId;
    protected double basePay;

    public Teacher(String name, String email,
                   String empId, double basePay) {

        super(name, email);

        this.empId = empId;
        this.basePay = basePay;
    }

    @Override
    public String getRole() {
        return "Teacher";
    }

    public double calculatePay() {
        return basePay;
    }

    public void conductSession() {
        System.out.println(name + " runs core session");
    }
}