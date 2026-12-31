package com.placementadda.day06;
import java.util.ArrayList;
import java.util.List;

public class College {
    private String name;
    private List<Department> departments = new ArrayList<>();
    public College(String name) {
        this.name = name;
    }
    public Department addDepartment(String code, String title) {

        Department d = new Department(code, title);

        departments.add(d);

        return d;
    }

    public void display() {
        System.out.println("College: " + name);

        for (Department d : departments) {
            d.display();
        }
    }
}