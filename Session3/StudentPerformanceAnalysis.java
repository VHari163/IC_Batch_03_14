package Session3;
import java.sql.*;
import java.util.Scanner;

public class StudentPerformanceAnalysis {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/student_db";
        String username = "root";
        String password = "your_password";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Database Connected Successfully!");

            int choice;

            do {
                System.out.println("\n===== STUDENT PERFORMANCE ANALYSIS =====");
                System.out.println("1. Total Number of Students");
                System.out.println("2. Average Marks");
                System.out.println("3. Highest and Lowest Marks");
                System.out.println("4. Students Scoring Above Average");
                System.out.println("5. Department-Wise Student Count");
                System.out.println("6. Department-Wise Average Marks");
                System.out.println("7. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    // 1. Total Number of Students
                    case 1: {
                        String query = "SELECT COUNT(*) AS total_students FROM students";

                        PreparedStatement ps = con.prepareStatement(query);
                        ResultSet rs = ps.executeQuery();

                        if (rs.next()) {
                            System.out.println("Total Students: " +
                                    rs.getInt("total_students"));
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    // 2. Average Marks
                    case 2: {
                        String query = "SELECT AVG(marks) AS average_marks FROM students";

                        PreparedStatement ps = con.prepareStatement(query);
                        ResultSet rs = ps.executeQuery();

                        if (rs.next()) {
                            System.out.println("Average Marks: " +
                                    rs.getDouble("average_marks"));
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    // 3. Highest and Lowest Marks
                    case 3: {
                        String query = "SELECT MAX(marks) AS highest_marks, " +
                                "MIN(marks) AS lowest_marks FROM students";

                        PreparedStatement ps = con.prepareStatement(query);
                        ResultSet rs = ps.executeQuery();

                        if (rs.next()) {
                            System.out.println("Highest Marks: " +
                                    rs.getDouble("highest_marks"));

                            System.out.println("Lowest Marks: " +
                                    rs.getDouble("lowest_marks"));
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    // 4. Students Scoring Above Average
                    case 4: {
                        String query = "SELECT * FROM students " +
                                "WHERE marks > (SELECT AVG(marks) FROM students)";

                        PreparedStatement ps = con.prepareStatement(query);
                        ResultSet rs = ps.executeQuery();

                        boolean found = false;

                        while (rs.next()) {
                            found = true;

                            System.out.println("\nStudent ID: " +
                                    rs.getInt("student_id"));

                            System.out.println("Student Name: " +
                                    rs.getString("student_name"));

                            System.out.println("Department: " +
                                    rs.getString("department"));

                            System.out.println("Marks: " +
                                    rs.getDouble("marks"));
                        }

                        if (!found) {
                            System.out.println("No Students Found!");
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    // 5. Department-Wise Student Count
                    case 5: {
                        String query = "SELECT department, COUNT(*) AS student_count " +
                                "FROM students GROUP BY department";

                        PreparedStatement ps = con.prepareStatement(query);
                        ResultSet rs = ps.executeQuery();

                        while (rs.next()) {
                            System.out.println("\nDepartment: " +
                                    rs.getString("department"));

                            System.out.println("Student Count: " +
                                    rs.getInt("student_count"));
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    // 6. Department-Wise Average Marks
                    case 6: {
                        String query = "SELECT department, AVG(marks) AS average_marks " +
                                "FROM students GROUP BY department";

                        PreparedStatement ps = con.prepareStatement(query);
                        ResultSet rs = ps.executeQuery();

                        while (rs.next()) {
                            System.out.println("\nDepartment: " +
                                    rs.getString("department"));

                            System.out.println("Average Marks: " +
                                    rs.getDouble("average_marks"));
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    case 7:
                        System.out.println("Exiting Student Performance Analysis...");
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
