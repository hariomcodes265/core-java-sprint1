
package com.placementadda.day04;

public class PythonTeacher extends Teacher {

    private final String spec;
    private final int projectGuide;

    public PythonTeacher(int id, String name, double salary,
                         String mobile, String spec, int projects) {

        super(id, name, salary, mobile);

        this.spec = spec;

        if (projects < 0) {
            throw new IllegalArgumentException("Invalid projects");
        }

        this.projectGuide = projects;
    }
    public double calculateSalary() {
        return salary + projectGuide * 2000;
    }

    public void teachPython() {
        System.out.println(name + " teaching Python + " + spec);
    }
}
