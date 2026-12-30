
package com.placementadda.day04;
public class Main {

    public static void main(String[] args) {

        TrainingInstitute i = new TrainingInstitute();
        JavaTeacher jt = new JavaTeacher(101, "Rahul", 30000, "9876543210", "Spring Boot", 2);
        PythonTeacher pt = new PythonTeacher(102, "Amit", 25000, "9876543211", "Django", 3);
        Student s1 = new Student("S101", "Rohit", "Java", 15000);
        Student s2 = new Student("S102", "Sumit", "Python", 12000);
        i.addTeacher(jt);
        i.addTeacher(pt);
        i.addStudent(s1);
        i.addStudent(s2);
        System.out.println("----- Teacher Payroll -----");
        i.printPayroll();
        System.out.println("\n----- Student Details -----");
        i.printStudents();
        jt.teachJava();
        pt.teachPython();
    }
}
