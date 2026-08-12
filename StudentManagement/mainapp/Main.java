package mainapp;

import models.Student;
import models.Course;
import services.EnrollmentManager;

import java.util.Scanner;

/**
 * Entry point for the Student Management System (Part 2 - with packages).
 * Provides a menu-driven console interface for adding students/courses,
 * enrolling students, listing, searching, and sorting.
 */
public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static EnrollmentManager manager = new EnrollmentManager();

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
                    addCourse();
                    break;
                case 3:
                    enrollStudent();
                    break;
                case 4:
                    listStudents();
                    break;
                case 5:
                    listCourses();
                    break;
                case 6:
                    searchStudentById();
                    break;
                case 7:
                    sortStudentsByName();
                    break;
                case 8:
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
        System.out.println("2. Add Course");
        System.out.println("3. Enroll Student in Course");
        System.out.println("4. List Students");
        System.out.println("5. List Courses");
        System.out.println("6. Search Student by ID");
        System.out.println("7. Sort Students by Name");
        System.out.println("8. Exit");
        System.out.print("Enter your choice: ");
    }

    /**
     * Collects input and adds a new student via the EnrollmentManager.
     */
    private static void addStudent() {
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine().trim();

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine().trim();

        boolean added = manager.addStudent(id, name);
        System.out.println(added ? "Student added successfully.\n" : "Student list is full.\n");
    }

    /**
     * Collects input and adds a new course via the EnrollmentManager.
     */
    private static void addCourse() {
        System.out.print("Enter Course Code: ");
        String code = scanner.nextLine().trim();

        System.out.print("Enter Course Title: ");
        String title = scanner.nextLine().trim();

        boolean added = manager.addCourse(code, title);
        System.out.println(added ? "Course added successfully.\n" : "Course list is full.\n");
    }

    /**
     * Collects input and enrolls a student in a course.
     */
    private static void enrollStudent() {
        System.out.print("Enter Student ID: ");
        String studentId = scanner.nextLine().trim();

        System.out.print("Enter Course Code: ");
        String courseCode = scanner.nextLine().trim();

        String result = manager.enrollStudent(studentId, courseCode);
        System.out.println(result + "\n");
    }

    /**
     * Lists all registered students.
     */
    private static void listStudents() {
        Student[] all = manager.getAllStudents();
        if (all.length == 0) {
            System.out.println("No students to display.\n");
            return;
        }

        System.out.println("---- Student List ----");
        for (Student s : all) {
            System.out.println(s);
        }
        System.out.println();
    }

    /**
     * Lists all registered courses.
     */
    private static void listCourses() {
        Course[] all = manager.getAllCourses();
        if (all.length == 0) {
            System.out.println("No courses to display.\n");
            return;
        }

        System.out.println("---- Course List ----");
        for (Course c : all) {
            System.out.println(c);
        }
        System.out.println();
    }

    /**
     * Searches for a student by ID and displays their enrollments if found.
     */
    private static void searchStudentById() {
        System.out.print("Enter Student ID to search: ");
        String id = scanner.nextLine().trim();

        Student found = manager.searchStudentById(id);
        if (found == null) {
            System.out.println("No student found with ID: " + id + "\n");
            return;
        }

        System.out.println("Student found: " + found);
        String[] courses = manager.getEnrollmentsForStudent(id);
        if (courses.length == 0) {
            System.out.println("Enrolled in: (no courses)\n");
        } else {
            System.out.print("Enrolled in: ");
            for (int i = 0; i < courses.length; i++) {
                System.out.print(courses[i] + (i < courses.length - 1 ? ", " : ""));
            }
            System.out.println("\n");
        }
    }

    /**
     * Sorts and displays students by name.
     */
    private static void sortStudentsByName() {
        Student[] sorted = manager.sortStudentsByName();
        if (sorted.length == 0) {
            System.out.println("No students available to sort.\n");
            return;
        }

        System.out.println("Students sorted by name:");
        for (Student s : sorted) {
            System.out.println(s);
        }
        System.out.println();
    }
}
