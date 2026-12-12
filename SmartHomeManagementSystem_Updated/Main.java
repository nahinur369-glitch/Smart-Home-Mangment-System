import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        SmartHome smartHome = new SmartHome();
        LoginManager loginManager = new LoginManager();
        MenuManager menuManager = new MenuManager(smartHome, scanner);

        System.out.println("======================================");
        System.out.println("     SMART HOME MANAGEMENT SYSTEM");
        System.out.println("          Java OOP Lab Project");
        System.out.println("======================================");
        System.out.println("\nDemo Login Credentials");
        System.out.println("Username: admin");
        System.out.println("Password: 1234");

        boolean loginSuccessful = loginManager.login(scanner);

        if (loginSuccessful) {
            System.out.println("\nLogin Successful!");
            menuManager.displayMenu();
        } else {
            System.out.println("\nLogin Failed!");
        }
    }
}
