package Session3;
import java.sql.*;
import java.util.Scanner;

public class EmployeeBatchInsertion {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/company_db";
        String username = "root";
        String password = "your_password";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Database Connected Successfully!");

            String query = "INSERT INTO employees " +
                    "(employee_name, designation, department, salary) " +
                    "VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            int totalEmployees = 10;

            for (int i = 1; i <= totalEmployees; i++) {

                System.out.println("\nEnter Employee " + i + " Details:");

                System.out.print("Enter Employee Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Designation: ");
                String designation = sc.nextLine();

                System.out.print("Enter Department: ");
                String department = sc.nextLine();

                System.out.print("Enter Salary: ");
                double salary = sc.nextDouble();
                sc.nextLine();

                ps.setString(1, name);
                ps.setString(2, designation);
                ps.setString(3, department);
                ps.setDouble(4, salary);

                // Add current employee record to batch
                ps.addBatch();
            }

            // Execute all employee insertions together
            int[] results = ps.executeBatch();

            int successCount = 0;

            for (int result : results) {

                if (result == 1 || result == Statement.SUCCESS_NO_INFO) {
                    successCount++;
                }
            }

            System.out.println("\n===== BATCH INSERTION RESULT =====");
            System.out.println("Total Employees: " + totalEmployees);
            System.out.println("Successfully Inserted: " + successCount);
            System.out.println("Failed Records: " + (totalEmployees - successCount));

            ps.close();
            con.close();

            System.out.println("Database Disconnected Successfully!");

        } catch (BatchUpdateException e) {

            System.out.println("Batch Execution Failed!");

            int[] results = e.getUpdateCounts();
            int successCount = 0;

            for (int result : results) {

                if (result == 1 || result == Statement.SUCCESS_NO_INFO) {
                    successCount++;
                }
            }

            System.out.println("Successfully Processed: " + successCount);
            System.out.println("Batch Error: " + e.getMessage());

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());

        }

        sc.close();
    }
}
