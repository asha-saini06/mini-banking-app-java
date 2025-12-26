package banking;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;
import java.io.FileInputStream;

/**
 * Conn class is responsible for creating and providing
 * a connection to the MySQL database.
 */
public class Conn {

    // Single shared Connection object
    private static Connection con;

    /**
     * Establishes and returns a database connection.
     * Uses db.properties file to avoid hardcoding credentials.
     */
    public static Connection getConnection() {
        try {
            // Load MySQL JDBC driver (required for older Java versions, safe to keep)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Load database configuration from properties file
            Properties props = new Properties();
            FileInputStream fis = new FileInputStream("src/db.properties");
            props.load(fis);

            // Read database credentials
            String url = props.getProperty("db.url");
            String user = props.getProperty("db.user");
            String password = props.getProperty("db.password");

            // Create connection to MySQL database
            con = DriverManager.getConnection(url, user, password);
            System.out.println("Database connected securely!");

        } catch (Exception e) {
            // Any issue with driver, file, or connection ends up here
            System.out.println("Database connection failed!");
            e.printStackTrace();
        }

        // Return connection (may be null if connection failed)
        return con;
    }
}
