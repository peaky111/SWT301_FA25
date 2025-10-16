package ducanh.lab4part2;

import java.util.Objects;
import java.util.logging.Logger;

public class HardcodedCredentials_Fixed {
    private static final Logger LOGGER = Logger.getLogger(HardcodedCredentials_Fixed.class.getName());
    private static final String ADMIN_USER = "admin";

    public static boolean login(String user, String pass) {
        String expectedPass = System.getenv("ADMIN_PASSWORD");
        if (Objects.equals(user, ADMIN_USER) && Objects.equals(pass, expectedPass)) {
            LOGGER.info("Login successful");
            return true;
        }
        LOGGER.warning("Login failed");
        return false;
    }
}
