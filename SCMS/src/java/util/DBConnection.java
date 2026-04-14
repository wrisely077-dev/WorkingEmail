package util;

import java.sql.*;

public class DBConnection {
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        String url = "jdbc:oracle:thin:@localhost:1521:xe"; // SID XE
        String user = "SYSTEM";         // my DB username
        String pass = "castro12345";    // my DB password
        return DriverManager.getConnection(url, user, pass);
    }
}