package JDBC;   

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class DeleteProduct {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Database connection details
        String url = "jdbc:mysql://localhost:3306/inventory_db";
        String username = "root";
        String password = "your_password";

        try {

            // 1. Establish JDBC connection
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

            // 2. Display existing products
            System.out.println("\nProduct Records Before Deletion:");

            String selectQuery = "SELECT * FROM products";

            PreparedStatement selectPs = con.prepareStatement(selectQuery);

            ResultSet rs = selectPs.executeQuery();

            while (rs.next()) {
                System.out.println(
                    rs.getInt("product_id") + " " +
                    rs.getString("product_name") + " " +
                    rs.getString("category") + " " +
                    rs.getDouble("price") + " " +
                    rs.getInt("quantity")
                );
            }

            rs.close();
            selectPs.close();

            // 3. Accept Product ID
            System.out.print("\nEnter Product ID to Delete: ");
            int id = sc.nextInt();

            // 4. Delete query
            String deleteQuery = "DELETE FROM products WHERE product_id = ?";

            PreparedStatement deletePs = con.prepareStatement(deleteQuery);

            deletePs.setInt(1, id);

            // 5. Execute delete query
            int rows = deletePs.executeUpdate();

            // 6. Check affected rows
            if (rows > 0) {
                System.out.println("\nProduct Deleted Successfully!");
            } else {
                System.out.println("\nProduct ID Not Found!");
            }

            System.out.println("Affected Rows: " + rows);

            deletePs.close();

            // 7. Verify deletion by retrieving all products
            System.out.println("\nProduct Records After Deletion:");

            String verifyQuery = "SELECT * FROM products";

            PreparedStatement verifyPs = con.prepareStatement(verifyQuery);

            ResultSet verifyRs = verifyPs.executeQuery();

            while (verifyRs.next()) {
                System.out.println(
                    verifyRs.getInt("product_id") + " " +
                    verifyRs.getString("product_name") + " " +
                    verifyRs.getString("category") + " " +
                    verifyRs.getDouble("price") + " " +
                    verifyRs.getInt("quantity")
                );
            }

            verifyRs.close();
            verifyPs.close();

            // 8. Close connection
            con.close();

            System.out.println("\nDatabase Connection Closed!");

        } catch (Exception e) {

            System.out.println("Database Error: " + e.getMessage());

        }

        sc.close();
    }
}
