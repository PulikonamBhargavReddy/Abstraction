package com.abstraction3;

 class Main {

    public static void main(String[] args) {

        Student s = new Student(
                "student1",
                "student1@example.com",
                new String[]{"Math", "Science"},
                new int[]{90, 85}
        );

        s.accessDashboard();
        s.login();
        s.logout();
        s.updateProfile();

        System.out.println();

        Instructor i = new Instructor(
                "instructor1",
                "instructor1@example.com",
                new String[]{"Math 101"},
                new String[]{"Submission 1", "Submission 2"}
        );

        i.accessDashboard();
        i.login();
        i.logout();
        i.updateProfile();

        System.out.println();

        Admin a = new Admin(
                "admin1",
                "admin1@example.com",
                1000,
                50,
                new String[]{"Add User", "Remove User"}
        );

        a.accessDashboard();
        a.login();
        a.logout();
        a.updateProfile();
    }
}