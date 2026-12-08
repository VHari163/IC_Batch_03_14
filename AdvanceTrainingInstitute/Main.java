package AdvanceTrainingInstitute;


import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;
import java.math.BigDecimal;

import AdvanceTrainingInstitute.*; 

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        InstituteService service = new InstituteService();

        while (true) {

            System.out.println("\n===== TRAINING INSTITUTE MANAGEMENT =====");
            System.out.println("1. Insert Student");
            System.out.println("2. Insert Course");
            System.out.println("3. Enroll Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Display All Courses");
            System.out.println("6. Search Student by ID");
            System.out.println("7. Update Student Details");
            System.out.println("8. Delete Student");
            System.out.println("9. Display Students with Courses");
            System.out.println("10. Display Pending Fees");
            System.out.println("11. Display Course-wise Collection");
            System.out.println("12. Exit");

            System.out.print("Enter Your Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    Student student = new Student(
                            0, name, email, phone, department
                    );

                    if (service.addStudent(student)) {
                        System.out.println("Student Inserted Successfully!");
                    } else {
                        System.out.println("Student Insertion Failed!");
                    }

                    break;

                case 2:

                    System.out.print("Enter Course Name: ");
                    String courseName = sc.nextLine();

                    System.out.print("Enter Course Fee: ");
                    BigDecimal fee = sc.nextBigDecimal();

                    System.out.print("Enter Duration in Months: ");
                    int duration = sc.nextInt();

                    Course course = new Course(
                            0, courseName, fee, duration
                    );

                    if (service.addCourse(course)) {
                        System.out.println("Course Inserted Successfully!");
                    } else {
                        System.out.println("Course Insertion Failed!");
                    }

                    break;

                case 3:

                    System.out.print("Enter Student ID: ");
                    int studentId = sc.nextInt();

                    System.out.print("Enter Course ID: ");
                    int courseId = sc.nextInt();

                    System.out.print("Enter Amount Paid: ");
                    BigDecimal amount = sc.nextBigDecimal();

                    Enrollment enrollment = new Enrollment(
                            studentId, courseId, amount
                    );

                    if (service.enroll(enrollment)) {
                        System.out.println("Student Enrolled Successfully!");
                    } else {
                        System.out.println("Enrollment Failed!");
                    }

                    break;

                case 4:

                    ArrayList<Student> students = service.getStudents();

                    if (students.isEmpty()) {
                        System.out.println("No Students Found!");
                    } else {

                        System.out.println("\n===== STUDENT DETAILS =====");

                        for (Student s : students) {

                            System.out.println(
                                    s.getStudentId() + " | " +
                                    s.getStudentName() + " | " +
                                    s.getEmail() + " | " +
                                    s.getPhone() + " | " +
                                    s.getDepartment()
                            );
                        }
                    }

                    break;

                case 5:

                    HashMap<Integer, Course> courses =
                            service.getCourses();

                    if (courses.isEmpty()) {
                        System.out.println("No Courses Found!");
                    } else {

                        System.out.println("\n===== COURSE DETAILS =====");

                        for (Course c : courses.values()) {

                            System.out.println(
                                    c.getCourseId() + " | " +
                                    c.getCourseName() + " | Fee: " +
                                    c.getCourseFee() + " | Duration: " +
                                    c.getDuration() + " Months"
                            );
                        }
                    }

                    break;

                case 6:

                    System.out.print("Enter Student ID: ");
                    int searchId = sc.nextInt();

                    Student found = service.findStudent(searchId);

                    if (found != null) {

                        System.out.println("Student Found!");
                        System.out.println("ID: " + found.getStudentId());
                        System.out.println("Name: " + found.getStudentName());
                        System.out.println("Email: " + found.getEmail());
                        System.out.println("Phone: " + found.getPhone());
                        System.out.println("Department: " + found.getDepartment());

                    } else {
                        System.out.println("Student Not Found!");
                    }

                    break;

                case 7:

                    System.out.print("Enter Student ID: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Student Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Email: ");
                    String newEmail = sc.nextLine();

                    System.out.print("Enter New Phone: ");
                    String newPhone = sc.nextLine();

                    System.out.print("Enter New Department: ");
                    String newDepartment = sc.nextLine();

                    Student updatedStudent = new Student(
                            updateId,
                            newName,
                            newEmail,
                            newPhone,
                            newDepartment
                    );

                    if (service.updateStudent(updatedStudent)) {
                        System.out.println("Student Updated Successfully!");
                    } else {
                        System.out.println("Student Update Failed!");
                    }

                    break;

                case 8:

                    System.out.print("Enter Student ID to Delete: ");
                    int deleteId = sc.nextInt();

                    if (service.removeStudent(deleteId)) {
                        System.out.println("Student Deleted Successfully!");
                    } else {
                        System.out.println(
                                "Student Not Found or Has Existing Enrollments!"
                        );
                    }

                    break;

                case 9:

                    service.showStudentCourses();
                    break;

                case 10:

                    service.showPendingFees();
                    break;

                case 11:

                    service.showCourseCollection();
                    break;

                case 12:

                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }
}
