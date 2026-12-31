package com.placementadda.day07;

public class Person {
    String name;
    int age;
    public Person(String name,int age){
        this.name=name;
        this.age=age;
        System.out.println("Person constructor called");
    }
    void displayPerson(){
        System.out.println("Age="+age);
        System.out.println("Name="+name);
    }

}
