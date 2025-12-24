package banking;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BankManagement {

    // Create new account
    public static void createAccount(String name, int pass) {
        try {
            Connection con = Conn.getConnection();

            String sql = "INSERT INTO customer (cname, pass_code) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt(2, pass);

            ps.executeUpdate();
            System.out.println("✅ Account created successfully!");

        } catch (Exception e) {
            System.out.println("❌ Username already exists or error occurred.");
        }
    }

    // Login
    public static boolean login(String name, int pass) {
        try {
            Connection con = Conn.getConnection();

            String sql = "SELECT * FROM customer WHERE cname=? AND pass_code=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt(2, pass);

            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (Exception e) {
            System.out.println("Login error!");
        }
        return false;
    }

    // Check balance
    public static void checkBalance(String name) {
        try {
            Connection con = Conn.getConnection();

            String sql = "SELECT balance FROM customer WHERE cname=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println("💰 Current Balance: " + rs.getInt("balance"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Transfer money
    public static void transfer(String fromUser, String toUser, int amount) {
        try {
            Connection con = Conn.getConnection();

            // Check sender balance
            String checkSql = "SELECT balance FROM customer WHERE cname=?";
            PreparedStatement ps1 = con.prepareStatement(checkSql);
            ps1.setString(1, fromUser);
            ResultSet rs = ps1.executeQuery();

            if (!rs.next() || rs.getInt("balance") < amount) {
                System.out.println("❌ Insufficient balance!");
                return;
            }

            // Deduct from sender
            String debit = "UPDATE customer SET balance = balance - ? WHERE cname=?";
            PreparedStatement ps2 = con.prepareStatement(debit);
            ps2.setInt(1, amount);
            ps2.setString(2, fromUser);

            // Credit receiver
            String credit = "UPDATE customer SET balance = balance + ? WHERE cname=?";
            PreparedStatement ps3 = con.prepareStatement(credit);
            ps3.setInt(1, amount);
            ps3.setString(2, toUser);

            ps2.executeUpdate();
            ps3.executeUpdate();

            System.out.println("✅ Transfer successful!");

        } catch (Exception e) {
            System.out.println("❌ Transfer failed. Receiver may not exist.");
        }
    }
}
