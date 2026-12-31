package com.placementadda.day05;

public class Main {

    public static void main(String[] args) {

        TrainingInstitute i = new TrainingInstitute();

        Teacher t1 = new JavaTeacher("Aarav Mehta", "aarav@mail.com",60000);

        Teacher t2 = new PythonTeacher("Divya Joshi", "divya@mail.com", 55000);

        Teacher t3 = new LeadTeacher("Kabir Sen", "kabir@mail.com", 80000, 5);

        i.addStaff(t1);
        i.addStaff(t2);
        i.addStaff(t3);

        System.out.println("=== Runtime Polymorphism Dispatch ===");

        i.runAllSessions();
    }
}