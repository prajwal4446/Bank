import java.util.Scanner;

class UserLogin {
    // private fields (encapsulation)
    private String username = "admin";
    private String password = "admin123";

    // method to validate login
    public boolean validateLogin(String enteredUsername, String enteredPassword) {
        return username.equals(enteredUsername) && password.equals(enteredPassword);
    }
}

public class UserLoginTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        UserLogin user = new UserLogin();

        System.out.print("Enter Username: ");
        String uName = sc.nextLine();

        System.out.print("Enter Password: ");
        String pwd = sc.nextLine();

        if (user.validateLogin(uName, pwd)) {
            System.out.println("Login Successful!");
        } else {
            System.out.println("Invalid Username or Password!");
        }

        sc.close();
    }
}
