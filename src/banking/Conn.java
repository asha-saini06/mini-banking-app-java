package banking;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conn {

    private static Connection con;

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/BANK",
                "root",          // change if needed
                "your_password"  // change if needed
            );

        } catch (Exception e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
        return con;
    }
}
