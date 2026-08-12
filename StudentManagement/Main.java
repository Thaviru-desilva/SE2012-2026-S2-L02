import java.util.Scanner;

/**
 * Entry point for the Student Management System (Part 1 - no packages).
 * Provides a menu-driven console interface for adding, listing,
 * searching, and sorting students.
 */
public class Main {

    private static final int MAX_STUDENTS = 100;
    private static Student[] students = new Student[MAX_STUDENTS];
    private static int studentCount = 0;

    private static Scanner scanner = new Scanner(System.in);

    /**
     * Main method - program entry point. Displays the menu loop
     * and dispatches user choices using a switch statement.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMenu();
            String input = scanner.nextLine().trim();
            int choice;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.\n");
                continue;
            }

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    listStudents();
                    break;
                case 3:
                    searchStudentById();
                    break;
                case 4:
                    sortStudentsByName();
                    break;
                case 5:
                    running = false;
                    System.out.println("Exiting Student Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid option.\n");
            }
        }

        scanner.close();
    }

    /**
     * Prints the main menu options to the console.
     */
    private static void printMenu() {
        System.out.println("===== Student Management System =====");
        System.out.println("1. Add Student");
        System.out.println("2. List Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Sort Students by Name");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    /**
     * Adds a new student to the array after collecting
     * ID and name input from the user.
     */
    private static void addStudent() {
        if (studentCount >= MAX_STUDENTS) {
            System.out.println("Student list is full. Cannot add more students.\n");
            return;
        }

        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine().trim();

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine().trim();

        students[studentCount] = new Student(id, name);
        studentCount++;

        System.out.println("Student added successfully.\n");
    }

    /**
     * Lists all currently stored students.
     */
    private static void listStudents() {
        if (studentCount == 0) {
            System.out.println("No students to display.\n");
            return;
        }

        System.out.println("---- Student List ----");
        for (int i = 0; i < studentCount; i++) {
            System.out.println(students[i]);
        }
        System.out.println();
    }

    /**
     * Searches for a student by ID using linear search.
     */
    private static void searchStudentById() {
        if (studentCount == 0) {
            System.out.println("No students available to search.\n");
            return;
        }

        System.out.print("Enter Student ID to search: ");
        String id = scanner.nextLine().trim();

        boolean found = false;
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getStudentId().equalsIgnoreCase(id)) {
                System.out.println("Student found: " + students[i]);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No student found with ID: " + id);
        }
        System.out.println();
    }

    /**
     * Sorts the students array by name using bubble sort,
     * then displays the sorted list.
     */
    private static void sortStudentsByName() {
        if (studentCount == 0) {
            System.out.println("No students available to sort.\n");
            return;
        }

        for (int i = 0; i < studentCount - 1; i++) {
            for (int j = 0; j < studentCount - 1 - i; j++) {
                if (students[j].getName().compareToIgnoreCase(students[j + 1].getName()) > 0) {
                    Student temp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = temp;
                }
            }
        }

        System.out.println("Students sorted by name:");
        for (int i = 0; i < studentCount; i++) {
            System.out.println(students[i]);
        }
        System.out.println();
    }
}
