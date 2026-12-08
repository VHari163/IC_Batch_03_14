package JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class StudentInsertion {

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

            // 2. SQL Insert Query
            String query = "INSERT INTO students "
                         + "(student_name, email, department, marks) "
                         + "VALUES (?, ?, ?, ?)";

            // 3. Create PreparedStatement
            PreparedStatement ps = con.prepareStatement(query);

            // 4. Insert 5 student records
            for (int i = 1; i <= 5; i++) {

                System.out.println("\nEnter Student " + i + " Details:");

                System.out.print("Enter Student Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Email: ");
                String email = sc.nextLine();

                System.out.print("Enter Department: ");
                String department = sc.nextLine();

                System.out.print("Enter Marks: ");
                double marks = sc.nextDouble();

                sc.nextLine();

                // Set values
                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, department);
                ps.setDouble(4, marks);

                // Execute insert query
                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Student Inserted Successfully!");
                } else {
                    System.out.println("Student Insertion Failed!");
                }
            }

            // 5. Close connection
            ps.close();
            con.close();

            System.out.println("\nAll Student Records Inserted!");

        } catch (Exception e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        sc.close();
    }
}
