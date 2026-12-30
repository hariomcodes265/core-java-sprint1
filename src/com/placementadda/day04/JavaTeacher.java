package com.placementadda.day04;
public class JavaTeacher extends Teacher {
    private final String framework;
    private final int certificateCount;
    public JavaTeacher(int id, String name, double salary, String mobile, String framework, int certificateCount) {
        super(id, name, salary, mobile);
        if (certificateCount < 0) {
            throw new IllegalArgumentException("Invalid certificate");
        }
        this.framework = framework;
        this.certificateCount = certificateCount;
    }

    public double calculateSalary() {
        return salary + certificateCount * 3500;
    }

    public void teachJava() {
        System.out.println(name +  "teaching Java+ " + framework);
    }
}
