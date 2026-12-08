package Session2;

import java.sql.*;
import java.util.Scanner;

public class OnlineCourseEnrollment {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/course_db";
        String username = "root";
        String password = "your_password";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Database Connected Successfully!");

            int choice;

            do {
                System.out.println("\n===== ONLINE COURSE ENROLLMENT =====");
                System.out.println("1. Insert Enrollment Details");
                System.out.println("2. Display All Enrollments");
                System.out.println("3. Search Enrollment by Email");
                System.out.println("4. Update Amount Paid");
                System.out.println("5. Delete Enrollment");
                System.out.println("6. Display Students with Pending Fees");
                System.out.println("7. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    // 1. Insert Enrollment Details
                    case 1: {
                        System.out.print("Enter Student Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();

                        System.out.print("Enter Course Name: ");
                        String course = sc.nextLine();

                        System.out.print("Enter Course Fee: ");
                        double fee = sc.nextDouble();

                        System.out.print("Enter Amount Paid: ");
                        double paid = sc.nextDouble();
                        sc.nextLine();

                        if (fee < 0 || paid < 0 || paid > fee) {
                            System.out.println("Invalid Fee or Payment Amount!");
                            break;
                        }

                        System.out.print("Enter Status (Paid/Pending): ");
                        String status = sc.nextLine();

                        String query = "INSERT INTO enrollments " +
                                "(student_name, email, course_name, course_fee, amount_paid, status) " +
                                "VALUES (?, ?, ?, ?, ?, ?)";

                        PreparedStatement ps = con.prepareStatement(query);

                        ps.setString(1, name);
                        ps.setString(2, email);
                        ps.setString(3, course);
                        ps.setDouble(4, fee);
                        ps.setDouble(5, paid);
                        ps.setString(6, status);

                        int rows = ps.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Enrollment Added Successfully!");
                        }

                        ps.close();
                        break;
                    }

                    // 2. Display All Enrollments
                    case 2: {
                        String query = "SELECT * FROM enrollments";

                        PreparedStatement ps = con.prepareStatement(query);
                        ResultSet rs = ps.executeQuery();

                        while (rs.next()) {
                            System.out.println("\nEnrollment ID: " + rs.getInt("enrollment_id"));
                            System.out.println("Student Name: " + rs.getString("student_name"));
                            System.out.println("Email: " + rs.getString("email"));
                            System.out.println("Course Name: " + rs.getString("course_name"));
                            System.out.println("Course Fee: " + rs.getDouble("course_fee"));
                            System.out.println("Amount Paid: " + rs.getDouble("amount_paid"));
                            System.out.println("Status: " + rs.getString("status"));
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    // 3. Search Enrollment by Email
                    case 3: {
                        System.out.print("Enter Student Email: ");
                        String email = sc.nextLine();

                        String query = "SELECT * FROM enrollments WHERE email = ?";

                        PreparedStatement ps = con.prepareStatement(query);
                        ps.setString(1, email);

                        ResultSet rs = ps.executeQuery();

                        if (rs.next()) {
                            System.out.println("\nEnrollment Found!");
                            System.out.println("Enrollment ID: " + rs.getInt("enrollment_id"));
                            System.out.println("Student Name: " + rs.getString("student_name"));
                            System.out.println("Email: " + rs.getString("email"));
                            System.out.println("Course Name: " + rs.getString("course_name"));
                            System.out.println("Course Fee: " + rs.getDouble("course_fee"));
                            System.out.println("Amount Paid: " + rs.getDouble("amount_paid"));
                            System.out.println("Status: " + rs.getString("status"));
                        } else {
                            System.out.println("Enrollment Not Found!");
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    // 4. Update Amount Paid
                    case 4: {
                        System.out.print("Enter Enrollment ID: ");
                        int id = sc.nextInt();

                        System.out.print("Enter New Amount Paid: ");
                        double paid = sc.nextDouble();

                        String checkQuery = "SELECT course_fee FROM enrollments WHERE enrollment_id = ?";

                        PreparedStatement checkPs = con.prepareStatement(checkQuery);
                        checkPs.setInt(1, id);

                        ResultSet rs = checkPs.executeQuery();

                        if (rs.next()) {
                            double fee = rs.getDouble("course_fee");

                            if (paid < 0 || paid > fee) {
                                System.out.println("Invalid Payment Amount!");
                            } else {
                                String query = "UPDATE enrollments SET amount_paid = ?, " +
                                        "status = ? WHERE enrollment_id = ?";

                                String status = (paid >= fee) ? "Paid" : "Pending";

                                PreparedStatement ps = con.prepareStatement(query);

                                ps.setDouble(1, paid);
                                ps.setString(2, status);
                                ps.setInt(3, id);

                                int rows = ps.executeUpdate();

                                if (rows > 0) {
                                    System.out.println("Payment Updated Successfully!");
                                    System.out.println("Updated Status: " + status);
                                }

                                ps.close();
                            }
                        } else {
                            System.out.println("Enrollment ID Not Found!");
                        }

                        rs.close();
                        checkPs.close();
                        break;
                    }

                    // 5. Delete Enrollment
                    case 5: {
                        System.out.print("Enter Enrollment ID to Delete: ");
                        int id = sc.nextInt();

                        String query = "DELETE FROM enrollments WHERE enrollment_id = ?";

                        PreparedStatement ps = con.prepareStatement(query);
                        ps.setInt(1, id);

                        int rows = ps.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Enrollment Deleted Successfully!");
                        } else {
                            System.out.println("Enrollment ID Not Found!");
                        }

                        ps.close();
                        break;
                    }

                    // 6. Display Students with Pending Fees
                    case 6: {
                        String query = "SELECT * FROM enrollments " +
                                "WHERE amount_paid < course_fee";

                        PreparedStatement ps = con.prepareStatement(query);
                        ResultSet rs = ps.executeQuery();

                        boolean found = false;

                        while (rs.next()) {
                            found = true;

                            System.out.println("\nEnrollment ID: " + rs.getInt("enrollment_id"));
                            System.out.println("Student Name: " + rs.getString("student_name"));
                            System.out.println("Email: " + rs.getString("email"));
                            System.out.println("Course Name: " + rs.getString("course_name"));
                            System.out.println("Course Fee: " + rs.getDouble("course_fee"));
                            System.out.println("Amount Paid: " + rs.getDouble("amount_paid"));
                            System.out.println("Pending Amount: " +
                                    (rs.getDouble("course_fee") - rs.getDouble("amount_paid")));
                            System.out.println("Status: Pending");
                        }

                        if (!found) {
                            System.out.println("No Students Have Pending Fees!");
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    case 7:
                        System.out.println("Exiting Course Enrollment System...");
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
