package models;

/**
 * Represents a student with an ID and a name.
 */
public class Student {
    private String studentId;
    private String name;

    /**
     * Constructs a new Student.
     *
     * @param studentId the unique ID of the student
     * @param name      the name of the student
     */
    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    /**
     * Returns the student's ID.
     *
     * @return the student ID
     */
    public String getStudentId() {
        return studentId;
    }

    /**
     * Returns the student's name.
     *
     * @return the student name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the student's name.
     *
     * @param name the new name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns a formatted string representation of the student.
     *
     * @return string containing ID and name
     */
    @Override
    public String toString() {
        return "ID: " + studentId + " | Name: " + name;
    }
}
