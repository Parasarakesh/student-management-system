// StudentManagementSystem.java
// Entry point: console-based menu that drives the StudentDAO CRUD operations.

import java.util.List;
import java.util.Scanner;

public class StudentManagementSystem {

    private static final StudentDAO dao = new StudentDAO();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Quick connectivity check at startup
        if (DBConnection.getConnection() == null) {
            System.out.println("Could not connect to the database. Check DBConnection.java settings.");
            return;
        }
        System.out.println("Connected to database successfully!\n");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewAllStudents();
                case 3 -> searchStudent();
                case 4 -> updateStudent();
                case 5 -> deleteStudent();
                case 6 -> {
                    running = false;
                    DBConnection.closeConnection();
                    System.out.println("Goodbye!");
                }
                default -> System.out.println("Invalid choice. Please try again.\n");
            }
        }
        sc.close();
    }

    private static void printMenu() {
        System.out.println("=========================================");
        System.out.println("       STUDENT MANAGEMENT SYSTEM");
        System.out.println("=========================================");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by Name");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
        System.out.println("=========================================");
    }

    private static void addStudent() {
        System.out.println("\n--- Add New Student ---");
        String name = readString("Name: ");
        int age = readInt("Age: ");
        String course = readString("Course: ");
        String email = readString("Email: ");
        String phone = readString("Phone: ");

        Student student = new Student(name, age, course, email, phone);
        boolean success = dao.addStudent(student);

        if (success) {
            System.out.println("Student added successfully with ID: " + student.getId() + "\n");
        } else {
            System.out.println("Failed to add student.\n");
        }
    }

    private static void viewAllStudents() {
        System.out.println("\n--- All Students ---");
        List<Student> students = dao.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No students found.\n");
            return;
        }

        printHeader();
        for (Student s : students) {
            System.out.println(s);
        }
        System.out.println();
    }

    private static void searchStudent() {
        System.out.println("\n--- Search Student ---");
        String name = readString("Enter name (or part of it) to search: ");
        List<Student> results = dao.searchByName(name);

        if (results.isEmpty()) {
            System.out.println("No matching students found.\n");
            return;
        }

        printHeader();
        for (Student s : results) {
            System.out.println(s);
        }
        System.out.println();
    }

    private static void updateStudent() {
        System.out.println("\n--- Update Student ---");
        int id = readInt("Enter the ID of the student to update: ");
        Student existing = dao.getStudentById(id);

        if (existing == null) {
            System.out.println("No student found with ID: " + id + "\n");
            return;
        }

        System.out.println("Current details: " + existing);
        System.out.println("Enter new details (leave blank to keep current value):");

        String name = readString("Name [" + existing.getName() + "]: ");
        String ageStr = readString("Age [" + existing.getAge() + "]: ");
        String course = readString("Course [" + existing.getCourse() + "]: ");
        String email = readString("Email [" + existing.getEmail() + "]: ");
        String phone = readString("Phone [" + existing.getPhone() + "]: ");

        if (!name.isBlank()) existing.setName(name);
        if (!ageStr.isBlank()) existing.setAge(Integer.parseInt(ageStr));
        if (!course.isBlank()) existing.setCourse(course);
        if (!email.isBlank()) existing.setEmail(email);
        if (!phone.isBlank()) existing.setPhone(phone);

        boolean success = dao.updateStudent(existing);
        System.out.println(success ? "Student updated successfully.\n" : "Update failed.\n");
    }

    private static void deleteStudent() {
        System.out.println("\n--- Delete Student ---");
        int id = readInt("Enter the ID of the student to delete: ");

        boolean success = dao.deleteStudent(id);
        System.out.println(success ? "Student deleted successfully.\n" : "No student found with that ID.\n");
    }

    private static void printHeader() {
        System.out.printf("%-5s %-20s %-5s %-25s %-25s %-15s%n",
                "ID", "Name", "Age", "Course", "Email", "Phone");
        System.out.println("---------------------------------------------------------------------------------");
    }

    // ---- Input helpers ----
    private static String readString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
