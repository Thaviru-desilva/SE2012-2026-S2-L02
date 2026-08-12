package models;

/**
 * Represents a course with a course code and a title.
 */
public class Course {
    private String courseCode;
    private String title;

    /**
     * Constructs a new Course.
     *
     * @param courseCode the unique code of the course
     * @param title      the title of the course
     */
    public Course(String courseCode, String title) {
        this.courseCode = courseCode;
        this.title = title;
    }

    /**
     * Returns the course code.
     *
     * @return the course code
     */
    public String getCourseCode() {
        return courseCode;
    }

    /**
     * Returns the course title.
     *
     * @return the course title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Returns a formatted string representation of the course.
     *
     * @return string containing course code and title
     */
    @Override
    public String toString() {
        return "Code: " + courseCode + " | Title: " + title;
    }
}
