package in.kce.wad.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {

    private static final String URL =
        "jdbc:mysql://localhost:3306/db";

    private static final String USER = "root";
    private static final String PASSWORD = "Prasanna@2708";

    public static Connection getConnection()
            throws SQLException {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL driver missing", e);
        }

        return DriverManager.getConnection(
            URL, USER, PASSWORD);
    }
}