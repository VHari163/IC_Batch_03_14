package Session2;
import java.sql.*;
import java.util.Scanner;

public class VehicleServiceManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/vehicle_db";
        String username = "root";
        String password = "your_password";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Database Connected Successfully!");

            int choice;

            do {
                System.out.println("\n===== VEHICLE SERVICE MANAGEMENT =====");
                System.out.println("1. Register Vehicle Service");
                System.out.println("2. Display All Service Records");
                System.out.println("3. Search by Vehicle Number");
                System.out.println("4. Update Service Status");
                System.out.println("5. Update Service Charges");
                System.out.println("6. Delete Completed Service Record");
                System.out.println("7. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    // 1. Register Vehicle Service
                    case 1: {
                        System.out.print("Enter Customer Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Vehicle Number: ");
                        String vehicleNumber = sc.nextLine();

                        System.out.print("Enter Vehicle Model: ");
                        String model = sc.nextLine();

                        System.out.print("Enter Service Type: ");
                        String serviceType = sc.nextLine();

                        System.out.print("Enter Service Charge: ");
                        double charge = sc.nextDouble();
                        sc.nextLine();

                        if (charge < 0) {
                            System.out.println("Service Charge Cannot Be Negative!");
                            break;
                        }

                        System.out.print("Enter Service Status: ");
                        String status = sc.nextLine();

                        String query = "INSERT INTO vehicle_services " +
                                "(customer_name, vehicle_number, vehicle_model, " +
                                "service_type, service_charge, service_status) " +
                                "VALUES (?, ?, ?, ?, ?, ?)";

                        PreparedStatement ps = con.prepareStatement(query);

                        ps.setString(1, name);
                        ps.setString(2, vehicleNumber);
                        ps.setString(3, model);
                        ps.setString(4, serviceType);
                        ps.setDouble(5, charge);
                        ps.setString(6, status);

                        int rows = ps.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Vehicle Service Registered Successfully!");
                        }

                        ps.close();
                        break;
                    }

                    // 2. Display All Service Records
                    case 2: {
                        String query = "SELECT * FROM vehicle_services";

                        PreparedStatement ps = con.prepareStatement(query);
                        ResultSet rs = ps.executeQuery();

                        while (rs.next()) {
                            System.out.println("\nService ID: " + rs.getInt("service_id"));
                            System.out.println("Customer Name: " + rs.getString("customer_name"));
                            System.out.println("Vehicle Number: " + rs.getString("vehicle_number"));
                            System.out.println("Vehicle Model: " + rs.getString("vehicle_model"));
                            System.out.println("Service Type: " + rs.getString("service_type"));
                            System.out.println("Service Charge: " + rs.getDouble("service_charge"));
                            System.out.println("Service Status: " + rs.getString("service_status"));
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    // 3. Search by Vehicle Number
                    case 3: {
                        System.out.print("Enter Vehicle Number: ");
                        String vehicleNumber = sc.nextLine();

                        String query = "SELECT * FROM vehicle_services WHERE vehicle_number = ?";

                        PreparedStatement ps = con.prepareStatement(query);
                        ps.setString(1, vehicleNumber);

                        ResultSet rs = ps.executeQuery();

                        if (rs.next()) {
                            System.out.println("\nService Record Found!");

                            do {
                                System.out.println("\nService ID: " + rs.getInt("service_id"));
                                System.out.println("Customer Name: " + rs.getString("customer_name"));
                                System.out.println("Vehicle Number: " + rs.getString("vehicle_number"));
                                System.out.println("Vehicle Model: " + rs.getString("vehicle_model"));
                                System.out.println("Service Type: " + rs.getString("service_type"));
                                System.out.println("Service Charge: " + rs.getDouble("service_charge"));
                                System.out.println("Service Status: " + rs.getString("service_status"));
                            } while (rs.next());

                        } else {
                            System.out.println("Vehicle Service Record Not Found!");
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    // 4. Update Service Status
                    case 4: {
                        System.out.print("Enter Service ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Service Status: ");
                        String status = sc.nextLine();

                        String query = "UPDATE vehicle_services " +
                                "SET service_status = ? WHERE service_id = ?";

                        PreparedStatement ps = con.prepareStatement(query);

                        ps.setString(1, status);
                        ps.setInt(2, id);

                        int rows = ps.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Service Status Updated Successfully!");
                        } else {
                            System.out.println("Service ID Not Found!");
                        }

                        ps.close();
                        break;
                    }

                    // 5. Update Service Charges
                    case 5: {
                        System.out.print("Enter Service ID: ");
                        int id = sc.nextInt();

                        System.out.print("Enter New Service Charge: ");
                        double charge = sc.nextDouble();

                        if (charge < 0) {
                            System.out.println("Service Charge Cannot Be Negative!");
                            break;
                        }

                        String query = "UPDATE vehicle_services " +
                                "SET service_charge = ? WHERE service_id = ?";

                        PreparedStatement ps = con.prepareStatement(query);

                        ps.setDouble(1, charge);
                        ps.setInt(2, id);

                        int rows = ps.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Service Charge Updated Successfully!");
                        } else {
                            System.out.println("Service ID Not Found!");
                        }

                        ps.close();
                        break;
                    }

                    // 6. Delete Completed Service Record
                    case 6: {
                        System.out.print("Enter Service ID to Delete: ");
                        int id = sc.nextInt();

                        String query = "DELETE FROM vehicle_services " +
                                "WHERE service_id = ? AND service_status = 'Completed'";

                        PreparedStatement ps = con.prepareStatement(query);
                        ps.setInt(1, id);

                        int rows = ps.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Completed Service Record Deleted Successfully!");
                        } else {
                            System.out.println("Record Not Found or Service Is Not Completed!");
                        }

                        ps.close();
                        break;
                    }

                    case 7:
                        System.out.println("Exiting Vehicle Service Management System...");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 7);

            con.close();
            System.out.println("Database Disconnected Successfully!");

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        sc.close();
    }
}
