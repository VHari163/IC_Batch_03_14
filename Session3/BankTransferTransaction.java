package Session3;
import java.sql.*;
import java.util.Scanner;
import java.math.BigDecimal;

public class BankTransferTransaction {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/bank_db";
        String username = "root";
        String password = "your_password";

        try (Connection con = DriverManager.getConnection(url, username, password)) {

            System.out.println("Database Connected Successfully!");

            // Disable automatic commit
            con.setAutoCommit(false);

            try {

                System.out.print("Enter Sender Account Number: ");
                String sender = sc.nextLine();

                System.out.print("Enter Receiver Account Number: ");
                String receiver = sc.nextLine();

                System.out.print("Enter Transfer Amount: ");
                BigDecimal amount = sc.nextBigDecimal();

                if (sender.equals(receiver)) {
                    System.out.println("Sender and Receiver accounts cannot be the same!");
                    con.rollback();
                    return;
                }

                if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                    System.out.println("Transfer amount must be greater than zero!");
                    con.rollback();
                    return;
                }

                // Check sender account and balance
                String senderQuery =
                        "SELECT balance FROM accounts WHERE account_number = ?";

                BigDecimal senderBalance = null;

                try (PreparedStatement ps = con.prepareStatement(senderQuery)) {

                    ps.setString(1, sender);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (rs.next()) {
                            senderBalance = rs.getBigDecimal("balance");
                        }
                    }
                }

                if (senderBalance == null) {
                    System.out.println("Sender account not found!");
                    con.rollback();
                    return;
                }

                // Check receiver account
                String receiverQuery =
                        "SELECT account_id FROM accounts WHERE account_number = ?";

                boolean receiverExists = false;

                try (PreparedStatement ps = con.prepareStatement(receiverQuery)) {

                    ps.setString(1, receiver);

                    try (ResultSet rs = ps.executeQuery()) {
                        receiverExists = rs.next();
                    }
                }

                if (!receiverExists) {
                    System.out.println("Receiver account not found!");
                    con.rollback();
                    return;
                }

                // Check available balance
                if (senderBalance.compareTo(amount) < 0) {
                    System.out.println("Insufficient Balance!");
                    con.rollback();
                    return;
                }

                // Deduct money from sender
                String deductQuery =
                        "UPDATE accounts SET balance = balance - ? " +
                        "WHERE account_number = ? AND balance >= ?";

                int deductRows;

                try (PreparedStatement ps = con.prepareStatement(deductQuery)) {

                    ps.setBigDecimal(1, amount);
                    ps.setString(2, sender);
                    ps.setBigDecimal(3, amount);

                    deductRows = ps.executeUpdate();
                }

                if (deductRows != 1) {
                    throw new SQLException("Sender balance deduction failed!");
                }

                // Add money to receiver
                String addQuery =
                        "UPDATE accounts SET balance = balance + ? " +
                        "WHERE account_number = ?";

                int addRows;

                try (PreparedStatement ps = con.prepareStatement(addQuery)) {

                    ps.setBigDecimal(1, amount);
                    ps.setString(2, receiver);

                    addRows = ps.executeUpdate();
                }

                if (addRows != 1) {
                    throw new SQLException("Receiver balance update failed!");
                }

                // Save both updates permanently
                con.commit();

                System.out.println("\n===== TRANSACTION SUCCESSFUL =====");
                System.out.println("Sender Account: " + sender);
                System.out.println("Receiver Account: " + receiver);
                System.out.println("Transferred Amount: " + amount);

            } catch (SQLException e) {

                // Undo all changes if something fails
                con.rollback();

                System.out.println("\nTransaction Failed!");
                System.out.println("Changes Rolled Back.");
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println("\nDatabase Transaction Completed.");

        } catch (SQLException e) {

            System.out.println("Database Connection Error: " + e.getMessage());

        }

        sc.close();
    }
}
