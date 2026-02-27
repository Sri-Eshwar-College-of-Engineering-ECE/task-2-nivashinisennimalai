package repository;

import model.*;

public class UserRepository {

    public User createUser(String name, int choice) {

        switch (choice) {
            case 1:
                return new Student(name);
            case 2:
                return new Teacher(name);
            case 3:
                return new Admin(name);
            default:
                return null;
        }
    }
}