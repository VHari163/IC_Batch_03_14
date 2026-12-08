package Employee_Project;
import java.util.ArrayList;

public class EmployeeService {

    EmployeeDAO dao = new EmployeeDAO();

    // Insert Employee
    public boolean addEmployee(Employee emp) {

        if (emp.getEmployeeName().isEmpty() ||
            emp.getSalary() <= 0) {

            System.out.println("Invalid Employee Details!");
            return false;
        }

        return dao.insertEmployee(emp);
    }

    // Display All Employees
    public ArrayList<Employee> displayEmployees() {

        return dao.getAllEmployees();
    }

    // Search Employee
    public Employee findEmployee(int id) {

        return dao.searchEmployee(id);
    }

    // Update Salary
    public boolean changeSalary(int id, double salary) {

        if (salary <= 0) {
            System.out.println("Salary must be greater than zero!");
            return false;
        }

        return dao.updateSalary(id, salary);
    }

    // Delete Employee
    public boolean removeEmployee(int id) {

        return dao.deleteEmployee(id);
    }
}
