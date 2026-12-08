package Session2;

import java.sql.*;
import java.util.Scanner;
import java.math.BigDecimal;

public class BankingManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/bank_db";
        String username = "root";
        String password = "your_password";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Database Connected Successfully!");

            int choice;

            do {
                System.out.println("\n===== BANKING MANAGEMENT SYSTEM =====");
                System.out.println("1. Create New Account");
                System.out.println("2. Display All Accounts");
                System.out.println("3. Search Account by Number");
                System.out.println("4. Deposit Money");
                System.out.println("5. Withdraw Money");
                System.out.println("6. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    // 1. Create New Account
                    case 1: {
                        System.out.print("Enter Account Holder Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Account Number: ");
                        String accountNumber = sc.nextLine();

                        System.out.print("Enter Initial Balance: ");
                        BigDecimal balance = sc.nextBigDecimal();

                        if (balance.compareTo(BigDecimal.ZERO) < 0) {
                            System.out.println("Initial Balance Cannot Be Negative!");
                            break;
                        }

                        String query = "INSERT INTO accounts " +
                                "(account_holder, account_number, balance) VALUES (?, ?, ?)";

                        PreparedStatement ps = con.prepareStatement(query);

                        ps.setString(1, name);
                        ps.setString(2, accountNumber);
                        ps.setBigDecimal(3, balance);

                        int rows = ps.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Account Created Successfully!");
                        }

                        ps.close();
                        break;
                    }

                    // 2. Display All Accounts
                    case 2: {
                        String query = "SELECT * FROM accounts";

                        PreparedStatement ps = con.prepareStatement(query);
                        ResultSet rs = ps.executeQuery();

                        while (rs.next()) {
                            System.out.println("\nAccount ID: " + rs.getInt("account_id"));
                            System.out.println("Account Holder: " + rs.getString("account_holder"));
                            System.out.println("Account Number: " + rs.getString("account_number"));
                            System.out.println("Balance: " + rs.getBigDecimal("balance"));
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    // 3. Search Account by Number
                    case 3: {
                        System.out.print("Enter Account Number: ");
                        String accountNumber = sc.nextLine();

                        String query = "SELECT * FROM accounts WHERE account_number = ?";

                        PreparedStatement ps = con.prepareStatement(query);
                        ps.setString(1, accountNumber);

                        ResultSet rs = ps.executeQuery();

                        if (rs.next()) {
                            System.out.println("\nAccount Found!");
                            System.out.println("Account ID: " + rs.getInt("account_id"));
                            System.out.println("Account Holder: " + rs.getString("account_holder"));
                            System.out.println("Account Number: " + rs.getString("account_number"));
                            System.out.println("Balance: " + rs.getBigDecimal("balance"));
                        } else {
                            System.out.println("Account Not Found!");
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    // 4. Deposit Money
                    case 4: {
                        System.out.print("Enter Account Number: ");
                        String accountNumber = sc.nextLine();

                        System.out.print("Enter Deposit Amount: ");
                        BigDecimal amount = sc.nextBigDecimal();

                        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                            System.out.println("Deposit Amount Must Be Greater Than Zero!");
                            break;
                        }

                        String query = "UPDATE accounts SET balance = balance + ? " +
                                "WHERE account_number = ?";

                        PreparedStatement ps = con.prepareStatement(query);

                        ps.setBigDecimal(1, amount);
                        ps.setString(2, accountNumber);

                        int rows = ps.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Money Deposited Successfully!");
                        } else {
                            System.out.println("Account Not Found!");
                        }

                        ps.close();
                        break;
                    }

                    // 5. Withdraw Money
                    case 5: {
                        System.out.print("Enter Account Number: ");
                        String accountNumber = sc.nextLine();

                        System.out.print("Enter Withdrawal Amount: ");
                        BigDecimal amount = sc.nextBigDecimal();

                        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                            System.out.println("Withdrawal Amount Must Be Greater Than Zero!");
                            break;
                        }

                        String query = "UPDATE accounts SET balance = balance - ? " +
                                "WHERE account_number = ? AND balance >= ?";

                        PreparedStatement ps = con.prepareStatement(query);

                        ps.setBigDecimal(1, amount);
                        ps.setString(2, accountNumber);
                        ps.setBigDecimal(3, amount);

                        int rows = ps.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Money Withdrawn Successfully!");
                        } else {
                            String checkQuery = "SELECT balance FROM accounts WHERE account_number = ?";

                            PreparedStatement checkPs = con.prepareStatement(checkQuery);
                            checkPs.setString(1, accountNumber);

                            ResultSet rs = checkPs.executeQuery();

                            if (rs.next()) {
                                System.out.println("Insufficient Balance!");
                                System.out.println("Available Balance: " + rs.getBigDecimal("balance"));
                            } else {
                                System.out.println("Account Not Found!");
                            }

                            rs.close();
                            checkPs.close();
                        }

                        ps.close();
                        break;
                    }

                    case 6:
                        System.out.println("Exiting Banking Management System...");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 6);

            con.close();
            System.out.println("Database Disconnected Successfully!");

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        sc.close();
    }
}
