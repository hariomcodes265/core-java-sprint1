package com.placementadda.day07;

public class SeniorTrainer extends Trainer {

    int experience;

    SeniorTrainer() {
        this("Unknown", 0, 0, 0, "Not Assigned", 0);
    }

    SeniorTrainer(String name, int age, int employeeId,
                  double salary, String subject, int experience) {

        super(name, age, employeeId, salary, subject);

        this.experience = experience;

        System.out.println("SeniorTrainer Constructor Called");
    }

    void displaySeniorTrainer() {
        displayTrainer();

        System.out.println("Experience: " + experience + " years");
    }
}