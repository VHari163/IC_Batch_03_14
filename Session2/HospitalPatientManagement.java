package Session2;

import java.sql.*;
import java.util.Scanner;

public class HospitalPatientManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/hospital_db";
        String username = "root";
        String password = "your_password";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Database Connected Successfully!");

            int choice;

            do {
                System.out.println("\n===== HOSPITAL PATIENT MANAGEMENT =====");
                System.out.println("1. Register New Patient");
                System.out.println("2. Display All Patients");
                System.out.println("3. Search Patient by ID");
                System.out.println("4. Update Doctor Name and Consultation Fee");
                System.out.println("5. Delete Patient");
                System.out.println("6. Display Patients by Doctor");
                System.out.println("7. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    // 1. Register New Patient
                    case 1: {
                        System.out.print("Enter Patient Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Disease: ");
                        String disease = sc.nextLine();

                        System.out.print("Enter Doctor Name: ");
                        String doctor = sc.nextLine();

                        System.out.print("Enter Consultation Fee: ");
                        double fee = sc.nextDouble();

                        String query = "INSERT INTO patients " +
                                "(patient_name, age, disease, doctor_name, consultation_fee) " +
                                "VALUES (?, ?, ?, ?, ?)";

                        PreparedStatement ps = con.prepareStatement(query);

                        ps.setString(1, name);
                        ps.setInt(2, age);
                        ps.setString(3, disease);
                        ps.setString(4, doctor);
                        ps.setDouble(5, fee);

                        int rows = ps.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Patient Registered Successfully!");
                        }

                        ps.close();
                        break;
                    }

                    // 2. Display All Patients
                    case 2: {
                        String query = "SELECT * FROM patients";

                        PreparedStatement ps = con.prepareStatement(query);
                        ResultSet rs = ps.executeQuery();

                        while (rs.next()) {
                            System.out.println("\nPatient ID: " + rs.getInt("patient_id"));
                            System.out.println("Patient Name: " + rs.getString("patient_name"));
                            System.out.println("Age: " + rs.getInt("age"));
                            System.out.println("Disease: " + rs.getString("disease"));
                            System.out.println("Doctor: " + rs.getString("doctor_name"));
                            System.out.println("Consultation Fee: " + rs.getDouble("consultation_fee"));
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    // 3. Search Patient by ID
                    case 3: {
                        System.out.print("Enter Patient ID: ");
                        int id = sc.nextInt();

                        String query = "SELECT * FROM patients WHERE patient_id = ?";

                        PreparedStatement ps = con.prepareStatement(query);
                        ps.setInt(1, id);

                        ResultSet rs = ps.executeQuery();

                        if (rs.next()) {
                            System.out.println("\nPatient Found!");
                            System.out.println("Patient ID: " + rs.getInt("patient_id"));
                            System.out.println("Patient Name: " + rs.getString("patient_name"));
                            System.out.println("Age: " + rs.getInt("age"));
                            System.out.println("Disease: " + rs.getString("disease"));
                            System.out.println("Doctor: " + rs.getString("doctor_name"));
                            System.out.println("Consultation Fee: " + rs.getDouble("consultation_fee"));
                        } else {
                            System.out.println("Patient Not Found!");
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    // 4. Update Doctor Name and Consultation Fee
                    case 4: {
                        System.out.print("Enter Patient ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Doctor Name: ");
                        String doctor = sc.nextLine();

                        System.out.print("Enter New Consultation Fee: ");
                        double fee = sc.nextDouble();

                        String query = "UPDATE patients SET doctor_name = ?, " +
                                "consultation_fee = ? WHERE patient_id = ?";

                        PreparedStatement ps = con.prepareStatement(query);

                        ps.setString(1, doctor);
                        ps.setDouble(2, fee);
                        ps.setInt(3, id);

                        int rows = ps.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Patient Details Updated Successfully!");
                        } else {
                            System.out.println("Patient ID Not Found!");
                        }

                        ps.close();
                        break;
                    }

                    // 5. Delete Patient
                    case 5: {
                        System.out.print("Enter Patient ID to Delete: ");
                        int id = sc.nextInt();

                        String query = "DELETE FROM patients WHERE patient_id = ?";

                        PreparedStatement ps = con.prepareStatement(query);
                        ps.setInt(1, id);

                        int rows = ps.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Patient Deleted Successfully!");
                        } else {
                            System.out.println("Patient ID Not Found!");
                        }

                        ps.close();
                        break;
                    }

                    // 6. Display Patients by Doctor
                    case 6: {
                        System.out.print("Enter Doctor Name: ");
                        String doctor = sc.nextLine();

                        String query = "SELECT * FROM patients WHERE doctor_name = ?";

                        PreparedStatement ps = con.prepareStatement(query);
                        ps.setString(1, doctor);

                        ResultSet rs = ps.executeQuery();

                        boolean found = false;

                        while (rs.next()) {
                            found = true;

                            System.out.println("\nPatient ID: " + rs.getInt("patient_id"));
                            System.out.println("Patient Name: " + rs.getString("patient_name"));
                            System.out.println("Age: " + rs.getInt("age"));
                            System.out.println("Disease: " + rs.getString("disease"));
                            System.out.println("Doctor: " + rs.getString("doctor_name"));
                            System.out.println("Consultation Fee: " + rs.getDouble("consultation_fee"));
                        }

                        if (!found) {
                            System.out.println("No Patients Found for This Doctor!");
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    case 7:
                        System.out.println("Exiting Hospital Management System...");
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
