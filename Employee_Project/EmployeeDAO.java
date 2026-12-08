package Employee_Project;

import java.sql.*;
import java.util.ArrayList;

public class EmployeeDAO {

    private static class DBConnection {
        private static Connection getConnection() throws SQLException {
            String url = System.getProperty("employee.db.url",
                    System.getenv("EMPLOYEE_DB_URL"));
            if (url == null || url.isBlank()) {
                throw new SQLException("Configure employee.db.url or EMPLOYEE_DB_URL");
            }

            String user = System.getProperty("employee.db.user",
                    System.getenv("EMPLOYEE_DB_USER"));
            String password = System.getProperty("employee.db.password",
                    System.getenv("EMPLOYEE_DB_PASSWORD"));
            if (user == null || user.isBlank()) {
                return DriverManager.getConnection(url);
            }
            return DriverManager.getConnection(url, user, password);
        }
    }

    // 1. Insert Employee
    public boolean insertEmployee(Employee emp) {

        String query = "INSERT INTO employees " +
                "(employee_name, designation, department, salary) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, emp.getEmployeeName());
            ps.setString(2, emp.getDesignation());
            ps.setString(3, emp.getDepartment());
            ps.setDouble(4, emp.getSalary());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    // 2. Retrieve All Employees
    public ArrayList<Employee> getAllEmployees() {

        ArrayList<Employee> employees = new ArrayList<>();

        String query = "SELECT * FROM employees";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {

                Employee emp = new Employee(
                        rs.getInt("employee_id"),
                        rs.getString("employee_name"),
                        rs.getString("designation"),
                        rs.getString("department"),
                        rs.getDouble("salary")
                );

                employees.add(emp);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return employees;
    }

    // 3. Search Employee by ID
    public Employee searchEmployee(int id) {

        String query =
                "SELECT * FROM employees WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Employee(
                            rs.getInt("employee_id"),
                            rs.getString("employee_name"),
                            rs.getString("designation"),
                            rs.getString("department"),
                            rs.getDouble("salary")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    // 4. Update Employee Salary
    public boolean updateSalary(int id, double salary) {

        String query =
                "UPDATE employees SET salary = ? WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    // 5. Delete Employee
    public boolean deleteEmployee(int id) {

        String query =
                "DELETE FROM employees WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
}
