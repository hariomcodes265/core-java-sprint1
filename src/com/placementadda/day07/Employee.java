package com.placementadda.day07;
public class Employee extends Person {

    int employeeId;
    double salary;

    Employee() {
        this("Unknown", 0, 0, 0);
    }

    Employee(String name, int age, int employeeId, double salary) {

        super(name, age);

        this.employeeId = employeeId;
        this.salary = salary;

        System.out.println("Employee Constructor Called");
    }

    void displayEmployee() {
        displayPerson();

        System.out.println("Employee ID: " + employeeId);
        System.out.println("Salary: " + salary);
    }
}