//package com.school;

//public class Main {
//    public static void main(String[] args) {
//        System.out.println("Welcome to the School Attendance System!");
//        System.out.println("Session 1: Project setup and orientation completed.");
//    }
//}

package com.school;

public class Main {
    public static void main(String[] args) {

        // Create array of 2 students
        Student[] students = new Student[2];

        students[0] = new Student();
        students[0].setDetails(1, "Alice");

        students[1] = new Student();
        students[1].setDetails(2, "Bob");

        // Create array of 2 courses
        Course[] courses = new Course[2];

        courses[0] = new Course();
        courses[0].setDetails("Cs101", "Intro to progeramming");

        courses[1] = new Course();
        courses[1].setDetails("Ma202", " Linear Algebra");

        // Display students
        System.out.println("=== Students ===");
        for (Student s : students) {
            s.displayDetails();
        }

        // Display courses
        System.out.println("\n=== Courses ===");
        for (Course c : courses) {
            c.displayDetails();
        }
    }
}