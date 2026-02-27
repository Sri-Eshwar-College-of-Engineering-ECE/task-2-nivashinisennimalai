package service;

import model.*;
import interfaces.Dashboard;

public class UserService implements Dashboard {

    private User user;

    public UserService(User user) {
        this.user = user;
    }

    @Override
    public void showDashboard() {

        System.out.println("Welcome " + user.getName());
        System.out.println("Role: " + user.getRole());

        switch (user.getRole()) {

            case "Student":
                System.out.println("1. View Courses");
                System.out.println("2. Submit Assignment");
                break;

            case "Teacher":
                System.out.println("1. Upload Materials");
                System.out.println("2. Grade Assignments");
                break;

            case "Admin":
                System.out.println("1. Manage Users");
                System.out.println("2. Generate Reports");
                break;

            default:
                System.out.println("Invalid Role");
        }
    }
}