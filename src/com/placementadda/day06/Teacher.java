package com.placementadda.day06;

public class Teacher {

    protected String name;

    public Teacher(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void assignCourse(Course course) {
        System.out.println(name + " teaches " + course.getTitle());
    }
}