package banking;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * BankManagement handles all database-related operations
 * such as account creation, login, balance check, and transfers.
 */
public class BankManagement {

    /**
     * Creates a new customer account.
     */
    public static void createAccount(String name, int pass) {
        try {
            // Get database connection
            Connection con = Conn.getConnection();

            // SQL query to insert new customer
            String sql = "INSERT INTO customer (cname, pass_code) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            // Set query parameters safely
            ps.setString(1, name);
            ps.setInt(2, pass);

            // Execute insert operation
            ps.executeUpdate();
            System.out.println("Account created successfully!");

        } catch (Exception e) {
            // Likely causes: duplicate username or SQL error
            e.printStackTrace();
        }
    }

    /**
     * Authenticates user login.
     */
    public static boolean login(String name, int pass) {
        try {
            Connection con = Conn.getConnection();

            // SQL query to validate credentials
            String sql = "SELECT * FROM customer WHERE cname=? AND pass_code=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setInt(2, pass);

            // Execute query and check if user exists
            ResultSet rs = ps.executeQuery();
            return rs.next(); // true if record found

        } catch (Exception e) {
            System.out.println("Login error!");
        }
        return false;
    }

    /**
     * Displays current balance of the logged-in user.
     */
    public static void checkBalance(String name) {
        try {
            Connection con = Conn.getConnection();

            String sql = "SELECT balance FROM customer WHERE cname=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println("Current Balance: " + rs.getInt("balance"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Transfers money from one user to another.
     */
    public static void transfer(String fromUser, String toUser, int amount) {
        try {
            Connection con = Conn.getConnection();

            // Step 1: Check sender balance
            String checkSql = "SELECT balance FROM customer WHERE cname=?";
            PreparedStatement ps1 = con.prepareStatement(checkSql);
            ps1.setString(1, fromUser);

            ResultSet rs = ps1.executeQuery();

            // If sender doesn't exist or balance is insufficient
            if (!rs.next() || rs.getInt("balance") < amount) {
                System.out.println("Insufficient balance!");
                return;
            }

            // Step 2: Deduct money from sender
            String debit = "UPDATE customer SET balance = balance - ? WHERE cname=?";
            PreparedStatement ps2 = con.prepareStatement(debit);
            ps2.setInt(1, amount);
            ps2.setString(2, fromUser);

            // Step 3: Add money to receiver
            String credit = "UPDATE customer SET balance = balance + ? WHERE cname=?";
            PreparedStatement ps3 = con.prepareStatement(credit);
            ps3.setInt(1, amount);
            ps3.setString(2, toUser);

            // Execute both updates
            ps2.executeUpdate();
            ps3.executeUpdate();

            System.out.println("Transfer successful!");

        } catch (Exception e) {
            // Receiver may not exist or DB error occurred
            System.out.println("Transfer failed. Receiver may not exist.");
        }
    }
}
