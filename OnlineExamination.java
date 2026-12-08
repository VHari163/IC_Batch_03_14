import java.util.*;
public class OnlineExamination {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // 1. ArrayList to store questions
        ArrayList<String> questions = new ArrayList<>();
        questions.add("1. Which language is used for Java development?");
        questions.add("2. Which collection stores unique values?");
        questions.add("3. Which keyword creates an object?");
        questions.add("4. Which collection follows FIFO?");
        questions.add("5. Which collection stores key-value pairs?");
        // Correct answers
        String[] answers = {"Java", "HashSet", "new", "Queue", "HashMap"};
        // 2. HashMap to store student scores
        HashMap<Integer, Integer> scores = new HashMap<>();
        // 3. HashSet to store unique student IDs
        HashSet<Integer> registeredStudents = new HashSet<>();
        // 4. Queue to maintain waiting list
        Queue<Integer> waitingList = new LinkedList<>();
        // 5. TreeMap to display rankings by student ID
        TreeMap<Integer, Integer> rankings = new TreeMap<>();
        int choice;
        do {
            System.out.println("\n===== ONLINE EXAMINATION SYSTEM =====");
            System.out.println("1. Register Student");
            System.out.println("2. Display Questions");
            System.out.println("3. Display Waiting List");
            System.out.println("4. Start Examination");
            System.out.println("5. Display Examination Results");
            System.out.println("6. Display All Registered Students");
            System.out.println("7. Exit");
            System.out.print("\nEnter Your Choice: ");
            choice = sc.nextInt();
            switch (choice) {
                // Register student
                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    if (registeredStudents.add(id)) {
                        waitingList.add(id);
                        System.out.println("Student Registered Successfully!");
                    } else {
                        System.out.println("Student Already Registered!");
                    }
                    break;
                // Display questions
                case 2:
                    System.out.println("\nExamination Questions:");
                    for (String question : questions) {
                        System.out.println(question);
                    }
                    break;
                // Display waiting list
                case 3:
                    System.out.println("\nExamination Waiting List:");
                    if (waitingList.isEmpty()) {
                        System.out.println("No Students Waiting!");
                    } else {
                        for (int student : waitingList) {
                            System.out.println(student);
                        }
                    }
                    break;
                // Start examination
                case 4:
                    if (waitingList.isEmpty()) {
                        System.out.println("No Students Available for Examination!");
                        break;
                    }
                    int studentId = waitingList.poll();
                    System.out.println("\nExamination Started!");
                    System.out.println("Student ID: " + studentId);
                    int score = 0;
                    for (int i = 0; i < questions.size(); i++) {
                        System.out.println("\n" + questions.get(i));
                        System.out.print("Enter Answer: ");
                        sc.nextLine();
                        String answer = sc.nextLine();
                        if (answer.equalsIgnoreCase(answers[i])) {
                            score = score + 2;
                        }
                    }
                    // Store student score
                    scores.put(studentId, score);
                    System.out.println("\nExamination Completed!");
                    System.out.println("Student ID: " + studentId);
                    System.out.println("Total Score: " + score + "/10");
                    break;
                // Display examination results
                case 5:
                    System.out.println("\nExamination Results:");
                    if (scores.isEmpty()) {
                        System.out.println("No Results Available!");
                    } else {
                        for (int student : scores.keySet()) {
                            System.out.println(
                                "Student ID: " + student +
                                " Score: " + scores.get(student)
                            );
                        }
                    }
                    break;
                // Display all registered students and scores
                case 6:
                    System.out.println("\nRegistered Students:");
                    if (registeredStudents.isEmpty()) {
                        System.out.println("No Students Registered!");
                    } else {
                        for (int student : registeredStudents) {
                            if (scores.containsKey(student)) {
                                rankings.put(student, scores.get(student));
                            } else {
                                rankings.put(student, -1);
                            }
                            System.out.println(
                                "Student ID: " + student +
                                " Score: " +
                                (scores.containsKey(student)
                                    ? scores.get(student)
                                    : "Not Attended")
                            );
                        }
                        System.out.println("\nStudents in ID Order:");
                        for (int student : rankings.keySet()) {
                            System.out.println(
                                "Student ID: " + student +
                                " Score: " +
                                (rankings.get(student) == -1
                                    ? "Not Attended"
                                    : rankings.get(student))
                            );
                        }
                    }
                    break;
                case 7:
                    System.out.println("Examination System Closed!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 7);
        sc.close();
    }
}
