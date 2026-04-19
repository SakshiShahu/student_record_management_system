import java.util.List;
import java.util.Scanner;

// MAIN CLASS — entry point of the program
// Handles user input and calls StudentDAO for all database operations

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static StudentDAO dao  = new StudentDAO();

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("   STUDENT RECORD MANAGEMENT SYSTEM    ");
        System.out.println("========================================");

        boolean running = true;

        while (running) {
            printMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewAllStudents();
                case 3 -> searchStudent();
                case 4 -> updateStudent();
                case 5 -> deleteStudent();
                case 6 -> {
                    DatabaseConnection.closeConnection();
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> System.out.println("✘ Invalid choice. Please enter 1–6.");
            }
        }

        scanner.close();
    }

    // ─────────────────────────────────────────
    // MENU
    // ─────────────────────────────────────────
    static void printMenu() {
        System.out.println("\n----------------------------------------");
        System.out.println("  1. Add Student");
        System.out.println("  2. View All Students");
        System.out.println("  3. Search Student by Roll Number");
        System.out.println("  4. Update Student");
        System.out.println("  5. Delete Student");
        System.out.println("  6. Exit");
        System.out.println("----------------------------------------");
    }

    // ─────────────────────────────────────────
    // ADD
    // ─────────────────────────────────────────
    static void addStudent() {
        System.out.println("\n--- ADD NEW STUDENT ---");
        System.out.print("Enter Name       : "); String name = scanner.nextLine();
        System.out.print("Enter Roll Number: "); String roll = scanner.nextLine();
        System.out.print("Enter Branch     : "); String branch = scanner.nextLine();
        double marks = getDoubleInput("Enter Marks (0-100): ");

        Student student = new Student(name, roll, branch, marks);
        if (dao.addStudent(student)) {
            System.out.println("✔ Student added successfully!");
        } else {
            System.out.println("✘ Failed to add student.");
        }
    }

    // ─────────────────────────────────────────
    // VIEW ALL
    // ─────────────────────────────────────────
    static void viewAllStudents() {
        System.out.println("\n--- ALL STUDENTS ---");
        List<Student> students = dao.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("+------+----------------------+------------+------------+--------+");
        System.out.println("| ID   | Name                 | Roll No    | Branch     | Marks  |");
        System.out.println("+------+----------------------+------------+------------+--------+");
        for (Student s : students) {
            System.out.println(s.toString());
        }
        System.out.println("+------+----------------------+------------+------------+--------+");
        System.out.println("Total records: " + students.size());
    }

    // ─────────────────────────────────────────
    // SEARCH
    // ─────────────────────────────────────────
    static void searchStudent() {
        System.out.println("\n--- SEARCH STUDENT ---");
        System.out.print("Enter Roll Number: ");
        String roll = scanner.nextLine();

        Student s = dao.getStudentByRoll(roll);
        if (s != null) {
            System.out.println("\nStudent Found:");
            System.out.println("  ID         : " + s.getId());
            System.out.println("  Name       : " + s.getName());
            System.out.println("  Roll Number: " + s.getRollNumber());
            System.out.println("  Branch     : " + s.getBranch());
            System.out.println("  Marks      : " + s.getMarks());
        } else {
            System.out.println("✘ No student found with roll number: " + roll);
        }
    }

    // ─────────────────────────────────────────
    // UPDATE
    // ─────────────────────────────────────────
    static void updateStudent() {
        System.out.println("\n--- UPDATE STUDENT ---");
        System.out.print("Enter Roll Number to update: ");
        String roll = scanner.nextLine();

        // First check if student exists
        Student existing = dao.getStudentByRoll(roll);
        if (existing == null) {
            System.out.println("✘ No student found with roll number: " + roll);
            return;
        }

        System.out.println("Current Branch: " + existing.getBranch() + "  |  Current Marks: " + existing.getMarks());
        System.out.print("Enter New Branch (or press Enter to keep same): ");
        String newBranch = scanner.nextLine();
        if (newBranch.isEmpty()) newBranch = existing.getBranch();

        double newMarks = getDoubleInput("Enter New Marks (0-100): ");

        if (dao.updateStudent(roll, newBranch, newMarks)) {
            System.out.println("✔ Student updated successfully!");
        } else {
            System.out.println("✘ Update failed.");
        }
    }

    // ─────────────────────────────────────────
    // DELETE
    // ─────────────────────────────────────────
    static void deleteStudent() {
        System.out.println("\n--- DELETE STUDENT ---");
        System.out.print("Enter Roll Number to delete: ");
        String roll = scanner.nextLine();

        // Confirm before deleting
        Student existing = dao.getStudentByRoll(roll);
        if (existing == null) {
            System.out.println("✘ No student found with roll number: " + roll);
            return;
        }

        System.out.print("Are you sure you want to delete " + existing.getName() + "? (yes/no): ");
        String confirm = scanner.nextLine();

        if (confirm.equalsIgnoreCase("yes")) {
            if (dao.deleteStudent(roll)) {
                System.out.println("✔ Student deleted successfully!");
            } else {
                System.out.println("✘ Delete failed.");
            }
        } else {
            System.out.println("Delete cancelled.");
        }
    }

    // ─────────────────────────────────────────
    // HELPER METHODS
    // ─────────────────────────────────────────
    static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int val = Integer.parseInt(scanner.nextLine().trim());
                return val;
            } catch (NumberFormatException e) {
                System.out.println("✘ Please enter a valid number.");
            }
        }
    }

    static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double val = Double.parseDouble(scanner.nextLine().trim());
                return val;
            } catch (NumberFormatException e) {
                System.out.println("✘ Please enter a valid decimal number.");
            }
        }
    }
}
