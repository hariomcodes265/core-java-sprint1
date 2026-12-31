package com.placementadda.day06;

public class CollegeRelationsDemo {

    public static void main(String[] args) {

        College college = new College("City Tech College");
        Department cse = college.addDepartment("CSE", "Computer Science");
        Teacher teacher = new Teacher("Prof. Suresh Kulkarni");
        cse.addTeacher(teacher);
        Course course = new Course("CS301", "Java Architecture", 55);
        teacher.assignCourse(course);
        Classroom room = new Classroom("LAB-204", 60);
        course.assignRoom(room);
        System.out.println("\n=== College Summary ===");
        college.display();
        System.out.println("\nRoom Check:");

        try {
            Course course2 = new Course("CS302", "Advanced Java", 70);
            course2.assignRoom(room);

        } catch (IllegalArgumentException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
        System.out.println("\nLifecycle Check:");

        System.out.println(teacher.getName() + " exists independently: true");
    }
}