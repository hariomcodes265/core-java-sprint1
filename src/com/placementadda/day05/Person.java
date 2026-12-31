package com.placementadda.day05;

public class Person {

    protected String name;
    protected String email;

    public Person(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getRole() {
        return "Person";
    }

    public void introduce() {
        System.out.println(getRole() + ": " + name);
    }
}
