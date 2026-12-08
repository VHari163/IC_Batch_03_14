package Employee_Project;


import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeService service = new EmployeeService();

        while (true) {

            System.out.println("\n===== EMPLOYEE MANAGEMENT =====");
            System.out.println("1. Insert Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Update Employee Salary");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");

            System.out.print("Enter Your Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Designation: ");
                    String designation = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    Employee emp = new Employee(
                            0, name, designation, department, salary
                    );

                    if (service.addEmployee(emp)) {
                        System.out.println("Employee Inserted Successfully!");
                    } else {
                        System.out.println("Employee Insertion Failed!");
                    }

                    break;

                case 2:

                    ArrayList<Employee> employees =
                            service.displayEmployees();

                    if (employees.isEmpty()) {
                        System.out.println("No Employee Records Found!");
                    } else {

                        System.out.println("\nEmployee Records:");

                        for (Employee e : employees) {

                            System.out.println(
                                    e.getEmployeeId() + " | " +
                                    e.getEmployeeName() + " | " +
                                    e.getDesignation() + " | " +
                                    e.getDepartment() + " | " +
                                    e.getSalary()
                            );
                        }
                    }

                    break;

                case 3:

                    System.out.print("Enter Employee ID: ");
                    int searchId = sc.nextInt();

                    Employee result = service.findEmployee(searchId);

                    if (result != null) {

                        System.out.println("Employee Found!");
                        System.out.println("ID: " + result.getEmployeeId());
                        System.out.println("Name: " + result.getEmployeeName());
                        System.out.println("Designation: " + result.getDesignation());
                        System.out.println("Department: " + result.getDepartment());
                        System.out.println("Salary: " + result.getSalary());

                    } else {
                        System.out.println("Employee Not Found!");
                    }

                    break;

                case 4:

                    System.out.print("Enter Employee ID: ");
                    int updateId = sc.nextInt();

                    System.out.print("Enter New Salary: ");
                    double newSalary = sc.nextDouble();

                    if (service.changeSalary(updateId, newSalary)) {
                        System.out.println("Salary Updated Successfully!");
                    } else {
                        System.out.println("Salary Update Failed!");
                    }

                    break;

                case 5:

                    System.out.print("Enter Employee ID: ");
                    int deleteId = sc.nextInt();

                    if (service.removeEmployee(deleteId)) {
                        System.out.println("Employee Deleted Successfully!");
                    } else {
                        System.out.println("Employee Not Found!");
                    }

                    break;

                case 6:

                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }
}
