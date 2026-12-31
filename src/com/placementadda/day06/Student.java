package com.placementadda.day06;

public class Student {

    private String rollNo;
    private String name;

    public Student(String rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }

    public void display() {
        System.out.println(rollNo + " " + name);
    }
}