package com.placementadda.day07;

public class Trainer extends Employee {

    String subject;

    Trainer() {
        this("Unknown", 0, 0, 0, "Not Assigned");
    }

    Trainer(String name, int age, int employeeId,
            double salary, String subject) {

        super(name, age, employeeId, salary);

        this.subject = subject;

        System.out.println("Trainer Constructor Called");
    }

    void displayTrainer() {
        displayEmployee();

        System.out.println("Subject: " + subject);
    }
}