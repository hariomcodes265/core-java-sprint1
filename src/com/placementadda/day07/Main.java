package com.placementadda.day07;
public class Main {
    public static void main(String[] args) {
        System.out.println("----- Employee Details -----");
        Employee e1 = new Employee("Rahul", 25, 101, 30000);
        e1.displayEmployee();
        System.out.println("\n----- Trainer Details -----");
        Trainer t1 = new Trainer("Amit", 28, 102, 40000, "Java");
        t1.displayTrainer();
        System.out.println("\n----- Senior Trainer Details -----");
        SeniorTrainer st1 = new SeniorTrainer("Rohit", 35, 103, 60000, "Python", 8);
        st1.displaySeniorTrainer();
        System.out.println("\n----- Manager Details -----");
        Manager m1 = new Manager("Priya", 40, 104, 80000, "IT");
        m1.displayManager();
    }
}