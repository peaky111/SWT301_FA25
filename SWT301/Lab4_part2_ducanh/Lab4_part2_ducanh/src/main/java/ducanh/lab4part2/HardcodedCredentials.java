package ducanh.lab4part2;

public class HardcodedCredentials {
    public static boolean login(String user, String pass) {
        if (user.equals("admin") && pass.equals("123456")) {
            System.out.println("Login successful");
            return true;
        }
        System.out.println("Login failed");
        return false;
    }
}
