package com.placementadda.day07;

public class Manager extends Employee {

    String department;

    Manager() {
        this("Unknown", 0, 0, 0, "Not Assigned");
    }

    Manager(String name, int age, int employeeId,
            double salary, String department) {

        super(name, age, employeeId, salary);

        this.department = department;

        System.out.println("Manager Constructor Called");
    }

    void displayManager() {
        displayEmployee();

        System.out.println("Department: " + department);
    }
}