package com.abstraction3;

class Student extends User {

    String[] enrolledCourses;
    int[] grades;

    public Student(String username, String email,
                   String[] enrolledCourses,
                   int[] grades) {

        super(username, email, "Student");

        this.enrolledCourses = enrolledCourses;
        this.grades = grades;
    }

    @Override
    void accessDashboard() {

        System.out.print("Accessing student dashboard: Enrolled Courses: ");

        for (int i = 0; i < enrolledCourses.length; i++) {

            System.out.print(enrolledCourses[i]);

            if (i != enrolledCourses.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.print("; Grades: ");

        for (int i = 0; i < grades.length; i++) {

            System.out.print(grades[i]);

            if (i != grades.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();
    }
}