package banking;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * Bank class acts as the entry point of the application.
 * Handles user interaction via console.
 */
public class Bank {

    // BufferedReader for fast console input
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) {

        // Main menu loop
        while (true) {
            try {
                System.out.println("\n===== MINI BANK =====");
                System.out.println("1. Create Account");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.print("Choose: ");

                int choice = Integer.parseInt(br.readLine());

                switch (choice) {
                    case 1 -> create();
                    case 2 -> login();
                    case 3 -> {
                        System.out.println("Thank you for banking!");
                        System.exit(0);
                    }
                    default -> System.out.println("Invalid option!");
                }

            } catch (Exception e) {
                // Handles invalid numeric input
                System.out.println("Invalid input!");
            }
        }
    }

    /**
     * Handles new account creation.
     */
    static void create() throws Exception {
        System.out.print("Enter username: ");
        String name = br.readLine();

        System.out.print("Set password (numbers only): ");
        int pass = Integer.parseInt(br.readLine());

        BankManagement.createAccount(name, pass);
    }

    /**
     * Handles login flow.
     */
    static void login() throws Exception {
        System.out.print("Username: ");
        String name = br.readLine();

        System.out.print("Password: ");
        int pass = Integer.parseInt(br.readLine());

        if (BankManagement.login(name, pass)) {
            System.out.println("Login successful!");
            dashboard(name);
        } else {
            System.out.println("Invalid credentials!");
        }
    }

    /**
     * Dashboard shown after successful login.
     */
    static void dashboard(String user) throws Exception {
        while (true) {
            System.out.println("\n--- Dashboard ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Transfer Money");
            System.out.println("3. Logout");
            System.out.print("Choose: ");

            int ch = Integer.parseInt(br.readLine());

            switch (ch) {
                case 1 -> BankManagement.checkBalance(user);

                case 2 -> {
                    System.out.print("Transfer to: ");
                    String to = br.readLine();
                    System.out.print("Amount: ");
                    int amt = Integer.parseInt(br.readLine());
                    BankManagement.transfer(user, to, amt);
                }

                case 3 -> {
                    System.out.println("Logged out.");
                    return;
                }
            }
        }
    }
}
