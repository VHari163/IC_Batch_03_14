package AdvanceTrainingInstitute.DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.math.BigDecimal;

import AdvanceTrainingInstitute.DBConnection;
import AdvanceTrainingInstitute.Model.*;

public class InstituteDAO {

    // 1. Insert Student
    public boolean insertStudent(Student s) {

        String query = "INSERT INTO students " +
                "(student_name, email, phone, department) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, s.getStudentName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getPhone());
            ps.setString(4, s.getDepartment());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Student Error: " + e.getMessage());
            return false;
        }
    }

    // 2. Insert Course
    public boolean insertCourse(Course c) {

        String query = "INSERT INTO courses " +
                "(course_name, course_fee, duration) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, c.getCourseName());
            ps.setBigDecimal(2, c.getCourseFee());
            ps.setInt(3, c.getDuration());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Course Error: " + e.getMessage());
            return false;
        }
    }

    // 3. Retrieve Students into ArrayList
    public ArrayList<Student> getAllStudents() {

        ArrayList<Student> students = new ArrayList<>();

        String query = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {

                Student s = new Student(
                        rs.getInt("student_id"),
                        rs.getString("student_name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("department")
                );

                students.add(s);
            }

        } catch (SQLException e) {
            System.out.println("Student Retrieval Error: " + e.getMessage());
        }

        return students;
    }

    // 4. Retrieve Courses into HashMap
    public HashMap<Integer, Course> getAllCourses() {

        HashMap<Integer, Course> courses = new HashMap<>();

        String query = "SELECT * FROM courses";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {

                Course c = new Course(
                        rs.getInt("course_id"),
                        rs.getString("course_name"),
                        rs.getBigDecimal("course_fee"),
                        rs.getInt("duration")
                );

                courses.put(c.getCourseId(), c);
            }

        } catch (SQLException e) {
            System.out.println("Course Retrieval Error: " + e.getMessage());
        }

        return courses;
    }

    // 5. Search Student by ID
    public Student searchStudent(int id) {

        String query = "SELECT * FROM students WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Student(
                            rs.getInt("student_id"),
                            rs.getString("student_name"),
                            rs.getString("email"),
                            rs.getString("phone"),
                            rs.getString("department")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    // 6. Update Student Details
    public boolean updateStudent(Student s) {

        String query = "UPDATE students SET student_name = ?, " +
                "email = ?, phone = ?, department = ? " +
                "WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, s.getStudentName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getPhone());
            ps.setString(4, s.getDepartment());
            ps.setInt(5, s.getStudentId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Update Error: " + e.getMessage());
            return false;
        }
    }

    // 7. Delete Student
    public boolean deleteStudent(int id) {

        String query = "DELETE FROM students WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(
                    "Cannot delete student. The student may have enrollments."
            );
            return false;
        }
    }

    // 8. Enroll Student using Transaction
    public boolean enrollStudent(Enrollment e) {

        String studentQuery =
                "SELECT student_id FROM students WHERE student_id = ?";

        String courseQuery =
                "SELECT course_fee FROM courses WHERE course_id = ?";

        String insertQuery = "INSERT INTO enrollments " +
                "(student_id, course_id, amount_paid, enrollment_status) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            // Start transaction
            con.setAutoCommit(false);

            try {

                // Check student
                boolean studentExists = false;

                try (PreparedStatement ps =
                             con.prepareStatement(studentQuery)) {

                    ps.setInt(1, e.getStudentId());

                    try (ResultSet rs = ps.executeQuery()) {
                        studentExists = rs.next();
                    }
                }

                if (!studentExists) {
                    throw new SQLException("Student ID does not exist!");
                }

                // Check course and get course fee
                BigDecimal courseFee = null;

                try (PreparedStatement ps =
                             con.prepareStatement(courseQuery)) {

                    ps.setInt(1, e.getCourseId());

                    try (ResultSet rs = ps.executeQuery()) {

                        if (rs.next()) {
                            courseFee = rs.getBigDecimal("course_fee");
                        }
                    }
                }

                if (courseFee == null) {
                    throw new SQLException("Course ID does not exist!");
                }

                // Validate payment
                if (e.getAmountPaid().compareTo(BigDecimal.ZERO) < 0 ||
                    e.getAmountPaid().compareTo(courseFee) > 0) {

                    throw new SQLException(
                            "Amount paid must be between zero and course fee!"
                    );
                }

                String status;

                if (e.getAmountPaid().compareTo(courseFee) == 0) {
                    status = "Paid";
                } else {
                    status = "Pending";
                }

                // Insert enrollment
                try (PreparedStatement ps =
                             con.prepareStatement(insertQuery)) {

                    ps.setInt(1, e.getStudentId());
                    ps.setInt(2, e.getCourseId());
                    ps.setBigDecimal(3, e.getAmountPaid());
                    ps.setString(4, status);

                    ps.executeUpdate();
                }

                // Save transaction
                con.commit();

                return true;

            } catch (SQLException ex) {

                // Undo transaction if any operation fails
                con.rollback();

                System.out.println(
                        "Enrollment Failed: " + ex.getMessage()
                );

                return false;
            }

        } catch (SQLException ex) {
            System.out.println("Database Error: " + ex.getMessage());
            return false;
        }
    }

    // 9. Display Students with Course Names
    public void displayStudentCourses() {

        String query = "SELECT s.student_id, s.student_name, " +
                "c.course_name, e.amount_paid " +
                "FROM enrollments e " +
                "JOIN students s ON e.student_id = s.student_id " +
                "JOIN courses c ON e.course_id = c.course_id " +
                "ORDER BY s.student_id";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            System.out.println("\nStudent Enrollment Details:");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("student_id") + " | " +
                        rs.getString("student_name") + " | " +
                        rs.getString("course_name") + " | Paid: " +
                        rs.getBigDecimal("amount_paid")
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // 10. Calculate Pending Fees
    public void displayPendingFees() {

        String query = "SELECT s.student_name, c.course_name, " +
                "c.course_fee, e.amount_paid, " +
                "(c.course_fee - e.amount_paid) AS pending_fee " +
                "FROM enrollments e " +
                "JOIN students s ON e.student_id = s.student_id " +
                "JOIN courses c ON e.course_id = c.course_id";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            System.out.println("\nPending Fee Details:");

            while (rs.next()) {

                System.out.println(
                        rs.getString("student_name") + " | " +
                        rs.getString("course_name") + " | Pending: " +
                        rs.getBigDecimal("pending_fee")
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // 11. Total Amount Collected per Course
    public void displayCourseCollection() {

        String query = "SELECT c.course_name, " +
                "SUM(e.amount_paid) AS total_collected " +
                "FROM courses c " +
                "LEFT JOIN enrollments e ON c.course_id = e.course_id " +
                "GROUP BY c.course_id, c.course_name";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            System.out.println("\nCourse-wise Collection:");

            while (rs.next()) {

                BigDecimal total = rs.getBigDecimal("total_collected");

                if (total == null) {
                    total = BigDecimal.ZERO;
                }

                System.out.println(
                        rs.getString("course_name") + " | " + total
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
