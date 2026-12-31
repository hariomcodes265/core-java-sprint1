package com.placementadda.day06;

import java.util.ArrayList;
import java.util.List;

public class Department {

    private String code;
    private String title;

    private List<Teacher> teachers = new ArrayList<>();

    public Department(String code, String title) {
        this.code = code;
        this.title = title;
    }

    public void addTeacher(Teacher teacher) {
        teachers.add(teacher);
    }

    public void display() {
        System.out.println("Department: " + code + " " + title);

        for (Teacher t : teachers) {
            System.out.println("Teacher: " + t.getName());
        }
    }
}