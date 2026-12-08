package JDBC;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class UpdateEmployeeSalary {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Database connection details
        String url = "jdbc:mysql://localhost:3306/company_db";
        String username = "root";
        String password = "Hari@1234";

        try {

            // 1. Establish JDBC connection
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

            // 2. Accept employee details
            System.out.print("\nEnter Employee ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Salary: ");
            double salary = sc.nextDouble();

            // 3. SQL Update Query
            String query = "UPDATE employees SET salary = ? WHERE employee_id = ?";

            // 4. Create PreparedStatement
            PreparedStatement ps = con.prepareStatement(query);

            // 5. Set values
            ps.setDouble(1, salary);
            ps.setInt(2, id);

            // 6. Execute update query
            int rows = ps.executeUpdate();

            // 7. Check affected rows
            if (rows > 0) {
                System.out.println("\nEmployee Salary Updated Successfully!");
                System.out.println("Affected Rows: " + rows);
            } else {
                System.out.println("\nEmployee ID Not Found!");
                System.out.println("Affected Rows: " + rows);
            }

            // 8. Close resources
            ps.close();
            con.close();

            System.out.println("\nDatabase Connection Closed!");

        } catch (Exception e) {

            System.out.println("Database Error: " + e.getMessage());

        }

        sc.close();
    }
}
