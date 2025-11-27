import java.util.Scanner;

public class Authenticator {

    public static boolean login(Scanner sc) {
        System.out.println("=== Login ===");
        System.out.print("Username: ");
        if (!sc.hasNextLine()) return false;
        String username = sc.nextLine();

        System.out.print("Password: ");
        if (!sc.hasNextLine()) return false;
        String password = sc.nextLine();

        return username.equals("admin") && password.equals("1234");
    }
}
