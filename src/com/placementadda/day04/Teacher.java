
package com.placementadda.day04;

public class Teacher {

    protected int id;
    protected String name;
    protected double salary;
    protected String mobile;

    public Teacher(int id, String name,double salary, String mobile) {

        this.id = id;
        this.name = name;
        this.salary = salary;
        this.mobile = mobile;
    }

    public double calculateSalary() {
        return salary;
    }

    public void display() {
        System.out.printf("%d %s | Salary %.2f | Mobile %s%n", id, name, calculateSalary(), mobile);
    }
}
