package Session3;
import java.sql.*;
import java.util.Scanner;

public class EmployeeDepartmentFiltering {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/company_db";
        String username = "root";
        String password = "your_password";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Database Connected Successfully!");

            int choice;

            do {
                System.out.println("\n===== EMPLOYEE DEPARTMENT FILTERING =====");
                System.out.println("1. Display Employees by Department");
                System.out.println("2. Display Employees Earning Above 40000");
                System.out.println("3. Display Employees Earning Between 30000 and 60000");
                System.out.println("4. Display Employees Sorted by Salary");
                System.out.println("5. Display Top 5 Highest-Paid Employees");
                System.out.println("6. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    // 1. Display Employees by Department
                    case 1: {
                        System.out.print("Enter Department Name: ");
                        String department = sc.nextLine();

                        String query = "SELECT * FROM employees WHERE department = ?";

                        PreparedStatement ps = con.prepareStatement(query);
                        ps.setString(1, department);

                        ResultSet rs = ps.executeQuery();

                        boolean found = false;

                        while (rs.next()) {
                            found = true;

                            System.out.println("\nEmployee ID: " + rs.getInt("employee_id"));
                            System.out.println("Name: " + rs.getString("employee_name"));
                            System.out.println("Designation: " + rs.getString("designation"));
                            System.out.println("Department: " + rs.getString("department"));
                            System.out.println("Salary: " + rs.getDouble("salary"));
                        }

                        if (!found) {
                            System.out.println("No Employees Found!");
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    // 2. Employees Earning Above 40000
                    case 2: {
                        String query = "SELECT * FROM employees WHERE salary > ?";

                        PreparedStatement ps = con.prepareStatement(query);
                        ps.setDouble(1, 40000);

                        ResultSet rs = ps.executeQuery();

                        while (rs.next()) {
                            System.out.println("\nEmployee ID: " + rs.getInt("employee_id"));
                            System.out.println("Name: " + rs.getString("employee_name"));
                            System.out.println("Department: " + rs.getString("department"));
                            System.out.println("Salary: " + rs.getDouble("salary"));
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    // 3. Employees Earning Between 30000 and 60000
                    case 3: {
                        String query = "SELECT * FROM employees WHERE salary BETWEEN ? AND ?";

                        PreparedStatement ps = con.prepareStatement(query);
                        ps.setDouble(1, 30000);
                        ps.setDouble(2, 60000);

                        ResultSet rs = ps.executeQuery();

                        while (rs.next()) {
                            System.out.println("\nEmployee ID: " + rs.getInt("employee_id"));
                            System.out.println("Name: " + rs.getString("employee_name"));
                            System.out.println("Department: " + rs.getString("department"));
                            System.out.println("Salary: " + rs.getDouble("salary"));
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    // 4. Display Employees Sorted by Salary
                    case 4: {
                        String query = "SELECT * FROM employees ORDER BY salary ASC";

                        PreparedStatement ps = con.prepareStatement(query);
                        ResultSet rs = ps.executeQuery();

                        while (rs.next()) {
                            System.out.println("\nEmployee ID: " + rs.getInt("employee_id"));
                            System.out.println("Name: " + rs.getString("employee_name"));
                            System.out.println("Department: " + rs.getString("department"));
                            System.out.println("Salary: " + rs.getDouble("salary"));
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    // 5. Top 5 Highest-Paid Employees
                    case 5: {
                        String query = "SELECT * FROM employees ORDER BY salary DESC LIMIT 5";

                        PreparedStatement ps = con.prepareStatement(query);
                        ResultSet rs = ps.executeQuery();

                        System.out.println("\n===== TOP 5 HIGHEST-PAID EMPLOYEES =====");

                        while (rs.next()) {
                            System.out.println("\nEmployee ID: " + rs.getInt("employee_id"));
                            System.out.println("Name: " + rs.getString("employee_name"));
                            System.out.println("Department: " + rs.getString("department"));
                            System.out.println("Salary: " + rs.getDouble("salary"));
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    case 6:
                        System.out.println("Exiting Employee Filtering System...");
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
