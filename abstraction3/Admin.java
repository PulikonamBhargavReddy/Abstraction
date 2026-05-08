package com.abstraction3;

class Admin extends User {

    int visitors;
    int courses;
    String[] userManagementTools;

    public Admin(String username, String email,
                 int visitors, int courses,
                 String[] userManagementTools) {

        super(username, email, "Admin");

        this.visitors = visitors;
        this.courses = courses;
        this.userManagementTools = userManagementTools;
    }

    @Override
    void accessDashboard() {

        System.out.print("Accessing admin dashboard: Site Analytics Visitors: "
                + visitors + ", Courses: " + courses);

        System.out.print("; User Management Tools: ");

        for (int i = 0; i < userManagementTools.length; i++) {

            System.out.print(userManagementTools[i]);

            if (i != userManagementTools.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();
    }
}