package com.placementadda.day04;
import java.util.ArrayList;
import java.util.List;
public class TrainingInstitute {

    private final List<Teacher> teachers = new ArrayList<>();
    private final List<Student> students = new ArrayList<>();

    public void addTeacher(Teacher teacher) {
        teachers.add(teacher);
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void printPayroll() {

        double total = 0;

        for (Teacher teacher : teachers) {

            teacher.display();
            total += teacher.calculateSalary();
        }

        System.out.printf("Total Monthly Payroll: Rs. %.2f%n", total);
    }

    public void printStudents() {

        System.out.println("Enrolled Students (" + students.size() + "):");

        for (Student student : students) {
            student.display();
        }
    }
}

  