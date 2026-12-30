
package com.placementadda.day04;

public class Student {

    String studentid;
    String name;
    String track;
    double feepaid;

    public Student(String id, String name,
                   String track, double feepaid) {

        this.studentid = id;
        this.name = name;
        this.track = track;
        this.feepaid = feepaid;
    }

    public void display() {
        System.out.println("[" + studentid + "] " + name + " | " + track);
    }
}
