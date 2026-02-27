package main;


import java.util.Scanner;
import model.User;
import repository.UserRepository;
import service.UserService;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UserRepository repo = new UserRepository();

        System.out.println("Enter your name:");
        String name = sc.nextLine();

        System.out.println("Select Role: 1-Student 2-Teacher 3-Admin");
        int choice = sc.nextInt();

        User user = repo.createUser(name, choice);

        if (user == null) {
            System.out.println("Invalid Role Selected!");
            return;
        }

        UserService service = new UserService(user);
        service.showDashboard();

        sc.close();
    }
}
