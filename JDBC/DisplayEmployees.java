package JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

public class DisplayEmployees {

    public static void main(String[] args) {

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

            // 2. Create Statement
            Statement st = con.createStatement();

            // 3. SQL SELECT query
            String query = "SELECT * FROM employees";

            // 4. Execute query
            ResultSet rs = st.executeQuery(query);

            // 5. Display employee records
            System.out.println("\n========== EMPLOYEE DETAILS ==========");

            System.out.printf("%-10s %-15s %-15s %-15s %-10s%n",
                "ID", "NAME", "DESIGNATION", "DEPARTMENT", "SALARY");

            System.out.println("--------------------------------------------------------------------------");

            while (rs.next()) {

                int id = rs.getInt("employee_id");
                String name = rs.getString("employee_name");
                String designation = rs.getString("designation");
                String department = rs.getString("department");
                double salary = rs.getDouble("salary");

                System.out.printf("%-10d %-15s %-15s %-15s %.2f%n",
                    id, name, designation, department, salary);
            }

            // 6. Close resources
            rs.close();
            st.close();
            con.close();

            System.out.println("\nDatabase Connection Closed!");

        } catch (Exception e) {

            System.out.println("Database Error: " + e.getMessage());

        }
    }
}
