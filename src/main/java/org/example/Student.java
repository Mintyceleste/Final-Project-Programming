package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.example.util.Util;

import java.util.ArrayList;
import java.util.List;

@EqualsAndHashCode
@Getter
@Setter
public class Student {
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private List<Course> registeredCourses;

    private static int nextId = 1;

    public enum Gender {
            MALE, FEMALE
    }

    public Student(String studentName, Gender gender, Address address, Department department) {
        this.studentId = String.format("S%06d", nextId++);
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
    }

    /**
     * checks if their registered for a course or not and registers them only if they are not in that course already
     * @param course the course taken
     * @return returns true or false if registered or not
     */
    public boolean registerCourse(Course course) {
        if (registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.add(course);
        course.getRegisteredStudents().add(this);

        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().add(null);
        }

        course.getFinalScores().add(null);

        return true;
    }

    /**
     * removes a registered course from student and removes the student from the course
     * @param course the course wanting to be dropped
     * @return true if dropped false if not
     */
    public boolean dropCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            return false;
        }

        int index = course.getRegisteredStudents().indexOf(this);

        registeredCourses.remove(course);
        course.getRegisteredStudents().remove(this);

        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().remove(index);
        }

        course.getFinalScores().remove(index);
        return true;
    }

    public String toSimplifiedString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", department='" + department.getDepartmentName() + '\'' +
                '}';
    }

    @Override
    public String toString() {
        String message = "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", gender='" + gender + '\'' +
                ", address=" + address +
                ", department=" + department +
                ", registeredCourses=[";

        for (Course course : registeredCourses) {
            message += "Course{" +
                    "courseId='" + course.getCourseId() + '\'' +
                    ", courseName='" + course.getCourseName() + '\'' +
                    ", department='" + course.getDepartment().getDepartmentName() + '\'' +
                    "}, ";
        }

        message += "]}";

        return message;
    }

    /**
     * Updates the student name in title case format
     * @param studentName the name of the student
     */
    public void setStudentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }
}
