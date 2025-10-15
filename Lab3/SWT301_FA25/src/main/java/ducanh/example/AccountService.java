package ducanh.example;

import java.util.HashSet;
import java.util.regex.Pattern;

public class AccountService {
    private HashSet<String> registeredUsernames = new HashSet<>();

    public boolean registerAccount(String username, String password, String email) {
        if (username == null || password == null || email == null) return false;

        if (username.length() <= 3) return false;

        if (registeredUsernames.contains(username)) return false;

        if (!isValidPassword(password)) return false;

        if (!isValidEmail(email)) return false;

        registeredUsernames.add(username);
        return true;
    }

    public boolean isValidEmail(String email) {
        String emailRegex = "^[\\w-.]+@[\\w-]+\\.[a-z]{2,}$";
        return Pattern.matches(emailRegex, email);
    }

    private boolean isValidPassword(String password) {
        if (password.length() <= 6) return false;

        boolean hasUpper = false, hasDigit = false, hasSpecial = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isDigit(c)) hasDigit = true;
            else if (!Character.isLetterOrDigit(c)) hasSpecial = true;
        }

        return hasUpper && hasDigit && hasSpecial;
    }

    public void resetAccounts() {
        registeredUsernames.clear();
    }
}
