package AdvanceTrainingInstitute.Service;



import AdvanceTrainingInstitute.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.math.BigDecimal;

public class InstituteService {

    private InstituteDAO dao = new InstituteDAO();

    // Add Student
    public boolean addStudent(Student s) {

        if (s.getStudentName().isEmpty() ||
            s.getEmail().isEmpty() ||
            s.getPhone().isEmpty() ||
            s.getDepartment().isEmpty()) {

            System.out.println("All student details are required!");
            return false;
        }

        return dao.insertStudent(s);
    }

    // Add Course
    public boolean addCourse(Course c) {

        if (c.getCourseName().isEmpty() ||
            c.getCourseFee().compareTo(BigDecimal.ZERO) <= 0 ||
            c.getDuration() <= 0) {

            System.out.println("Invalid Course Details!");
            return false;
        }

        return dao.insertCourse(c);
    }

    // Get Students
    public ArrayList<Student> getStudents() {
        return dao.getAllStudents();
    }

    // Get Courses
    public HashMap<Integer, Course> getCourses() {
        return dao.getAllCourses();
    }

    // Search Student
    public Student findStudent(int id) {
        return dao.searchStudent(id);
    }

    // Update Student
    public boolean updateStudent(Student s) {
        return dao.updateStudent(s);
    }

    // Delete Student
    public boolean removeStudent(int id) {
        return dao.deleteStudent(id);
    }

    // Enroll Student
    public boolean enroll(Enrollment e) {

        if (e.getAmountPaid() == null ||
            e.getAmountPaid().compareTo(BigDecimal.ZERO) < 0) {

            System.out.println("Invalid Payment Amount!");
            return false;
        }

        return dao.enrollStudent(e);
    }

    // Display Enrollment Details
    public void showStudentCourses() {
        dao.displayStudentCourses();
    }

    // Display Pending Fees
    public void showPendingFees() {
        dao.displayPendingFees();
    }

    // Display Course Collection
    public void showCourseCollection() {
        dao.displayCourseCollection();
    }
}
