package com.abstraction3;

class Instructor extends User {

    String[] createdCourses;
    String[] submissions;

    public Instructor(String username, String email,
                      String[] createdCourses,
                      String[] submissions) {

        super(username, email, "Instructor");

        this.createdCourses = createdCourses;
        this.submissions = submissions;
    }

    @Override
    void accessDashboard() {

        System.out.print("Accessing instructor dashboard: Created Courses: ");

        for (int i = 0; i < createdCourses.length; i++) {

            System.out.print(createdCourses[i]);

            if (i != createdCourses.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.print("; Student Submissions: ");

        for (int i = 0; i < submissions.length; i++) {

            System.out.print(submissions[i]);

            if (i != submissions.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();
    }
}