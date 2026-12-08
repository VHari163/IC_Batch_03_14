package Session2;

import java.sql.*;
import java.util.Scanner;

public class LibraryManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/library_db";
        String username = "root";
        String password = "your_password";

        try {

            // Database Connection
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

            int choice;

            do {
                System.out.println("\n===== LIBRARY MANAGEMENT =====");
                System.out.println("1. Insert New Book");
                System.out.println("2. Display All Books");
                System.out.println("3. Search Book by ID");
                System.out.println("4. Update Book Price and Copies");
                System.out.println("5. Delete Book");
                System.out.println("6. Display Available Books");
                System.out.println("7. Exit");

                System.out.print("\nEnter Your Choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    // Insert Book
                    case 1:
                        sc.nextLine();

                        System.out.print("Enter Book Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Author: ");
                        String author = sc.nextLine();

                        System.out.print("Enter Price: ");
                        double price = sc.nextDouble();

                        System.out.print("Enter Available Copies: ");
                        int copies = sc.nextInt();

                        String insert = "INSERT INTO books "
                            + "(book_name, author, price, available_copies) "
                            + "VALUES (?, ?, ?, ?)";

                        PreparedStatement ps1 = con.prepareStatement(insert);

                        ps1.setString(1, name);
                        ps1.setString(2, author);
                        ps1.setDouble(3, price);
                        ps1.setInt(4, copies);

                        int rows1 = ps1.executeUpdate();

                        if (rows1 > 0) {
                            System.out.println("Book Inserted Successfully!");
                        }

                        ps1.close();
                        break;

                    // Display All Books
                    case 2:
                        String select = "SELECT * FROM books";

                        PreparedStatement ps2 = con.prepareStatement(select);

                        ResultSet rs2 = ps2.executeQuery();

                        System.out.println("\nAll Book Records:");

                        while (rs2.next()) {
                            System.out.println(
                                rs2.getInt("book_id") + " " +
                                rs2.getString("book_name") + " " +
                                rs2.getString("author") + " " +
                                rs2.getDouble("price") + " " +
                                rs2.getInt("available_copies")
                            );
                        }

                        rs2.close();
                        ps2.close();
                        break;

                    // Search Book
                    case 3:
                        System.out.print("Enter Book ID: ");
                        int searchId = sc.nextInt();

                        String search = "SELECT * FROM books WHERE book_id = ?";

                        PreparedStatement ps3 = con.prepareStatement(search);

                        ps3.setInt(1, searchId);

                        ResultSet rs3 = ps3.executeQuery();

                        if (rs3.next()) {
                            System.out.println("Book Found!");
                            System.out.println("Book ID: " + rs3.getInt("book_id"));
                            System.out.println("Book Name: " + rs3.getString("book_name"));
                            System.out.println("Author: " + rs3.getString("author"));
                            System.out.println("Price: " + rs3.getDouble("price"));
                            System.out.println("Available Copies: " + rs3.getInt("available_copies"));
                        } else {
                            System.out.println("Book Not Found!");
                        }

                        rs3.close();
                        ps3.close();
                        break;

                    // Update Book
                    case 4:
                        System.out.print("Enter Book ID: ");
                        int updateId = sc.nextInt();

                        System.out.print("Enter New Price: ");
                        double newPrice = sc.nextDouble();

                        System.out.print("Enter New Available Copies: ");
                        int newCopies = sc.nextInt();

                        String update = "UPDATE books SET price = ?, "
                            + "available_copies = ? WHERE book_id = ?";

                        PreparedStatement ps4 = con.prepareStatement(update);

                        ps4.setDouble(1, newPrice);
                        ps4.setInt(2, newCopies);
                        ps4.setInt(3, updateId);

                        int rows4 = ps4.executeUpdate();

                        if (rows4 > 0) {
                            System.out.println("Book Updated Successfully!");
                        } else {
                            System.out.println("Book Not Found!");
                        }

                        ps4.close();
                        break;

                    // Delete Book
                    case 5:
                        System.out.print("Enter Book ID to Delete: ");
                        int deleteId = sc.nextInt();

                        String delete = "DELETE FROM books WHERE book_id = ?";

                        PreparedStatement ps5 = con.prepareStatement(delete);

                        ps5.setInt(1, deleteId);

                        int rows5 = ps5.executeUpdate();

                        if (rows5 > 0) {
                            System.out.println("Book Deleted Successfully!");
                        } else {
                            System.out.println("Book Not Found!");
                        }

                        ps5.close();
                        break;

                    // Display Available Books
                    case 6:
                        String available =
                            "SELECT * FROM books WHERE available_copies > 0";

                        PreparedStatement ps6 = con.prepareStatement(available);

                        ResultSet rs6 = ps6.executeQuery();

                        System.out.println("\nAvailable Books:");

                        while (rs6.next()) {
                            System.out.println(
                                rs6.getInt("book_id") + " " +
                                rs6.getString("book_name") + " " +
                                rs6.getString("author") + " " +
                                rs6.getInt("available_copies")
                            );
                        }

                        rs6.close();
                        ps6.close();
                        break;

                    case 7:
                        System.out.println("Library Management Closed!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 7);

            con.close();

        } catch (Exception e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        sc.close();
    }
}
