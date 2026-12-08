package JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class SearchStudent {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Database connection details
        String url = "jdbc:mysql://localhost:3306/student_db";
        String username = "root";
        String password = "Hari@1234";

        try {

            // 1. Establish JDBC connection
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

            // 2. Accept Student ID
            System.out.print("\nEnter Student ID to Search: ");
            int id = sc.nextInt();

            // 3. SQL Search Query
            String query = "SELECT * FROM students WHERE student_id = ?";

            // 4. Create PreparedStatement
            PreparedStatement ps = con.prepareStatement(query);

            // 5. Set Student ID
            ps.setInt(1, id);

            // 6. Execute SELECT query
            ResultSet rs = ps.executeQuery();

            // 7. Display student details
            if (rs.next()) {

                System.out.println("\nStudent Found!");

                System.out.println("Student ID: " +
                    rs.getInt("student_id"));

                System.out.println("Student Name: " +
                    rs.getString("student_name"));

                System.out.println("Email: " +
                    rs.getString("email"));

                System.out.println("Department: " +
                    rs.getString("department"));

                System.out.println("Marks: " +
                    rs.getDouble("marks"));

            } else {

                System.out.println("Student Not Found!");

            }

            // 8. Close resources
            rs.close();
            ps.close();
            con.close();

            System.out.println("\nDatabase Connection Closed!");

        } catch (Exception e) {

            System.out.println("Database Error: " + e.getMessage());

        }

        sc.close();
    }
}
