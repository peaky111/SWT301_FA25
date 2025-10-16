package ducanh.lab4part2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class SqlInjectionExample {
    public static int findUserId(String username) throws Exception {
        Connection conn = DriverManager.getConnection("jdbc:h2:mem:testdb");
        Statement st = conn.createStatement();
        String sql = "SELECT id FROM users WHERE username = '" + username + "'";
        ResultSet rs = st.executeQuery(sql);
        if (rs.next()) {
            return rs.getInt(1);
        }
        return -1;
    }
}
