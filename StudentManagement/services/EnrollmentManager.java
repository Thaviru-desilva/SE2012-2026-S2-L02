package services;

import models.Student;
import models.Course;

/**
 * Manages students, courses, and the enrollment relationships
 * between them. Provides array-based storage, searching, and
 * sorting operations used by the Student Management System.
 */
public class EnrollmentManager {

    private static final int MAX_STUDENTS = 100;
    private static final int MAX_COURSES = 50;

    private Student[] students = new Student[MAX_STUDENTS];
    private int studentCount = 0;

    private Course[] courses = new Course[MAX_COURSES];
    private int courseCount = 0;

    // enrollments[i] holds the course codes a student at students[i] is enrolled in
    private String[][] enrollments = new String[MAX_STUDENTS][MAX_COURSES];
    private int[] enrollmentCounts = new int[MAX_STUDENTS];

    /**
     * Adds a new student to the system.
     *
     * @param studentId the unique student ID
     * @param name      the student's name
     * @return true if the student was added, false if storage is full
     */
    public boolean addStudent(String studentId, String name) {
        if (studentCount >= MAX_STUDENTS) {
            return false;
        }
        students[studentCount] = new Student(studentId, name);
        studentCount++;
        return true;
    }

    /**
     * Adds a new course to the system.
     *
     * @param courseCode the unique course code
     * @param title      the course title
     * @return true if the course was added, false if storage is full
     */
    public boolean addCourse(String courseCode, String title) {
        if (courseCount >= MAX_COURSES) {
            return false;
        }
        courses[courseCount] = new Course(courseCode, title);
        courseCount++;
        return true;
    }

    /**
     * Enrolls a student in a course by looking up both by their IDs/codes.
     *
     * @param studentId  the ID of the student to enroll
     * @param courseCode the code of the course to enroll in
     * @return a status message describing the result of the operation
     */
    public String enrollStudent(String studentId, String courseCode) {
        int studentIndex = findStudentIndex(studentId);
        if (studentIndex == -1) {
            return "Error: No student found with ID " + studentId;
        }

        int courseIndex = findCourseIndex(courseCode);
        if (courseIndex == -1) {
            return "Error: No course found with code " + courseCode;
        }

        // Check if already enrolled
        for (int i = 0; i < enrollmentCounts[studentIndex]; i++) {
            if (enrollments[studentIndex][i].equalsIgnoreCase(courseCode)) {
                return "Student " + studentId + " is already enrolled in " + courseCode;
            }
        }

        if (enrollmentCounts[studentIndex] >= MAX_COURSES) {
            return "Error: Enrollment limit reached for student " + studentId;
        }

        enrollments[studentIndex][enrollmentCounts[studentIndex]] = courseCode;
        enrollmentCounts[studentIndex]++;

        return "Success: " + students[studentIndex].getName() + " enrolled in " + courses[courseIndex].getTitle();
    }

    /**
     * Returns the list of course codes a student is enrolled in.
     *
     * @param studentId the ID of the student
     * @return array of course codes, or an empty array if the student is not found
     */
    public String[] getEnrollmentsForStudent(String studentId) {
        int studentIndex = findStudentIndex(studentId);
        if (studentIndex == -1) {
            return new String[0];
        }

        String[] result = new String[enrollmentCounts[studentIndex]];
        for (int i = 0; i < enrollmentCounts[studentIndex]; i++) {
            result[i] = enrollments[studentIndex][i];
        }
        return result;
    }

    /**
     * Returns all currently registered students.
     *
     * @return array of students (sized to the current count)
     */
    public Student[] getAllStudents() {
        Student[] result = new Student[studentCount];
        System.arraycopy(students, 0, result, 0, studentCount);
        return result;
    }

    /**
     * Returns all currently registered courses.
     *
     * @return array of courses (sized to the current count)
     */
    public Course[] getAllCourses() {
        Course[] result = new Course[courseCount];
        System.arraycopy(courses, 0, result, 0, courseCount);
        return result;
    }

    /**
     * Searches for a student by ID using linear search.
     *
     * @param studentId the ID to search for
     * @return the matching Student, or null if not found
     */
    public Student searchStudentById(String studentId) {
        int index = findStudentIndex(studentId);
        return (index == -1) ? null : students[index];
    }

    /**
     * Sorts the internal student array by name using bubble sort.
     *
     * @return the sorted array of students
     */
    public Student[] sortStudentsByName() {
        for (int i = 0; i < studentCount - 1; i++) {
            for (int j = 0; j < studentCount - 1 - i; j++) {
                if (students[j].getName().compareToIgnoreCase(students[j + 1].getName()) > 0) {
                    Student temp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = temp;

                    // Keep enrollment records aligned with their student's new position
                    String[] tempEnroll = enrollments[j];
                    enrollments[j] = enrollments[j + 1];
                    enrollments[j + 1] = tempEnroll;

                    int tempCount = enrollmentCounts[j];
                    enrollmentCounts[j] = enrollmentCounts[j + 1];
                    enrollmentCounts[j + 1] = tempCount;
                }
            }
        }
        return getAllStudents();
    }

    /**
     * Returns the current number of registered students.
     *
     * @return student count
     */
    public int getStudentCount() {
        return studentCount;
    }

    /**
     * Returns the current number of registered courses.
     *
     * @return course count
     */
    public int getCourseCount() {
        return courseCount;
    }

    /**
     * Finds the array index of a student by ID using linear search.
     *
     * @param studentId the ID to search for
     * @return the index if found, or -1 if not found
     */
    private int findStudentIndex(String studentId) {
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getStudentId().equalsIgnoreCase(studentId)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Finds the array index of a course by code using linear search.
     *
     * @param courseCode the code to search for
     * @return the index if found, or -1 if not found
     */
    private int findCourseIndex(String courseCode) {
        for (int i = 0; i < courseCount; i++) {
            if (courses[i].getCourseCode().equalsIgnoreCase(courseCode)) {
                return i;
            }
        }
        return -1;
    }
}
