package Session3;
import java.sql.*;
import java.util.Scanner;

public class ProductInventoryAnalysis {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/inventory_db";
        String username = "root";
        String password = "your_password";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Database Connected Successfully!");

            int choice;

            do {
                System.out.println("\n===== PRODUCT INVENTORY ANALYSIS =====");
                System.out.println("1. Display Products with Quantity Below 10");
                System.out.println("2. Calculate Total Inventory Value");
                System.out.println("3. Display Products by Category");
                System.out.println("4. Find Most Expensive Product");
                System.out.println("5. Display Products Sorted by Price");
                System.out.println("6. Update Stock Quantity");
                System.out.println("7. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    // 1. Products with Quantity Below 10
                    case 1: {
                        String query = "SELECT * FROM products WHERE quantity < ?";

                        PreparedStatement ps = con.prepareStatement(query);
                        ps.setInt(1, 10);

                        ResultSet rs = ps.executeQuery();

                        boolean found = false;

                        while (rs.next()) {
                            found = true;

                            System.out.println("\nProduct ID: " + rs.getInt("product_id"));
                            System.out.println("Product Name: " + rs.getString("product_name"));
                            System.out.println("Category: " + rs.getString("category"));
                            System.out.println("Price: " + rs.getDouble("price"));
                            System.out.println("Quantity: " + rs.getInt("quantity"));
                        }

                        if (!found) {
                            System.out.println("No Products Found!");
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    // 2. Calculate Total Inventory Value
                    case 2: {
                        String query = "SELECT SUM(price * quantity) AS total_value FROM products";

                        PreparedStatement ps = con.prepareStatement(query);
                        ResultSet rs = ps.executeQuery();

                        if (rs.next()) {
                            System.out.println("Total Inventory Value: " +
                                    rs.getDouble("total_value"));
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    // 3. Display Products by Category
                    case 3: {
                        System.out.print("Enter Category: ");
                        String category = sc.nextLine();

                        String query = "SELECT * FROM products WHERE category = ?";

                        PreparedStatement ps = con.prepareStatement(query);
                        ps.setString(1, category);

                        ResultSet rs = ps.executeQuery();

                        boolean found = false;

                        while (rs.next()) {
                            found = true;

                            System.out.println("\nProduct ID: " + rs.getInt("product_id"));
                            System.out.println("Product Name: " + rs.getString("product_name"));
                            System.out.println("Category: " + rs.getString("category"));
                            System.out.println("Price: " + rs.getDouble("price"));
                            System.out.println("Quantity: " + rs.getInt("quantity"));
                        }

                        if (!found) {
                            System.out.println("No Products Found in This Category!");
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    // 4. Find Most Expensive Product
                    case 4: {
                        String query = "SELECT * FROM products ORDER BY price DESC LIMIT 1";

                        PreparedStatement ps = con.prepareStatement(query);
                        ResultSet rs = ps.executeQuery();

                        if (rs.next()) {
                            System.out.println("\nMost Expensive Product:");
                            System.out.println("Product ID: " + rs.getInt("product_id"));
                            System.out.println("Product Name: " + rs.getString("product_name"));
                            System.out.println("Category: " + rs.getString("category"));
                            System.out.println("Price: " + rs.getDouble("price"));
                            System.out.println("Quantity: " + rs.getInt("quantity"));
                        } else {
                            System.out.println("No Products Found!");
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    // 5. Display Products Sorted by Price
                    case 5: {
                        String query = "SELECT * FROM products ORDER BY price ASC";

                        PreparedStatement ps = con.prepareStatement(query);
                        ResultSet rs = ps.executeQuery();

                        while (rs.next()) {
                            System.out.println("\nProduct ID: " + rs.getInt("product_id"));
                            System.out.println("Product Name: " + rs.getString("product_name"));
                            System.out.println("Category: " + rs.getString("category"));
                            System.out.println("Price: " + rs.getDouble("price"));
                            System.out.println("Quantity: " + rs.getInt("quantity"));
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    // 6. Update Stock Quantity
                    case 6: {
                        System.out.print("Enter Product ID: ");
                        int id = sc.nextInt();

                        System.out.print("Enter New Stock Quantity Received: ");
                        int stock = sc.nextInt();

                        if (stock <= 0) {
                            System.out.println("Stock Quantity Must Be Greater Than Zero!");
                            break;
                        }

                        String query = "UPDATE products SET quantity = quantity + ? " +
                                "WHERE product_id = ?";

                        PreparedStatement ps = con.prepareStatement(query);

                        ps.setInt(1, stock);
                        ps.setInt(2, id);

                        int rows = ps.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Stock Updated Successfully!");
                        } else {
                            System.out.println("Product ID Not Found!");
                        }

                        ps.close();
                        break;
                    }

                    case 7:
                        System.out.println("Exiting Product Inventory Analysis...");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 7);

            con.close();

            System.out.println("Database Disconnected Successfully!");

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        sc.close();
    }
}
