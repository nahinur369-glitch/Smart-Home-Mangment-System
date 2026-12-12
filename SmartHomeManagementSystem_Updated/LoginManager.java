import java.util.Scanner;

public class LoginManager {
    private String username;
    private String password;

    public LoginManager() {
        username = "admin";
        password = "1234";
    }

    public LoginManager(String username, String password) {
        setUsername(username);
        setPassword(password);
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public boolean login(Scanner scanner) {
        System.out.print("Enter username: ");
        String user = scanner.nextLine();

        System.out.print("Enter password: ");
        String pass = scanner.nextLine();

        if (getUsername().equals(user)) {
            if (getPassword().equals(pass)) {
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }
}
