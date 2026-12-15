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
public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private List<Double> finalScores;

    private static int nextId = 1;

    public Course(String courseName, double credits, Department department) {
        this.courseId = String.format("C-%s-%02d", department.getDepartmentId(), nextId++);
        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();
    }

    /**
     * checks if the assignments weight is valid or not weight must be 100%
     * @return true or false true if it is false if not
     */
    public boolean isAssignmentWeightValid() {

        double total = 0;

        for (Assignment assignment : assignments) {
            total += assignment.getWeight();
        }

        return Math.abs(total - 100) < 0.0001;
    }

    /**
     * registers a student
     * @param student the student to be registered
     * @return the true or false if the student is registered or not
     */
    public boolean registerStudent(Student student) {
        if (registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);

        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }

        finalScores.add(null);
        return true;
    }

    /**
     * calculates the students wieghted average Individual average
     * @return the individual weighted average of the student
     */
    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];

        for (int i = 0; i < registeredStudents.size(); i++) {

            double sum = 0;

            for (Assignment assignment : assignments) {

                Integer score = assignment.getScores().get(i);

                if (score != null) {
                    sum += score * assignment.getWeight() / 100;
                }
            }

            averages[i] = (int) Math.round(sum);
        }

        return averages;
    }

    /**
     * adds a new assignment to the course
     * @param assignmentName the name of the assignment
     * @param weight the weight of the assignement
     * @return returns true
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);

        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }

        assignments.add(assignment);

        return true;
    }

    /**
     * generates assignment scores and calculates each students final score
     */
    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }

        int[] average = calcStudentsAverage();

        for (int i = 0; i < average.length; i++ ) {
            finalScores.set(i, (double) average[i]);
        }
    }

    /**
     * formatted displayed scores
     */
    public void displayScores() {
        System.out.println("Course: " + courseName + "(" + courseId + ")");

        System.out.printf("%-25s", "");

        for (Assignment assignment : assignments) {
           String name = assignment.getAssignmentName();
            System.out.printf("%18s", name);
        }

        System.out.printf("%18s%n", "Final score");

        for (int i = 0; i < registeredStudents.size(); i++) {
            Student student = registeredStudents.get(i);
            String studentName = student.getStudentName();

            System.out.printf("%-25s", studentName);

            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);
                System.out.printf("%18s", score);
            }

            Double finalScore = finalScores.get(i);
            System.out.printf("%18.0f%n", finalScore);
            }

        for (Assignment assignment : assignments) {
            double average = assignment.calcAssignmentAvg();
            System.out.printf("%18.0f", average);
        }

            System.out.println();
        }

    public String toSimplifiedString() {
        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", department='" + department.getDepartmentName() + '\'' +
                '}';
    }

    @Override
    public String toString() {
        String message = "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", department='" + department.getDepartmentName() + '\'' +
                ", assignments=" + assignments +
                ", registeredStudents=[";

        for (Student student : registeredStudents) {
            message += student.toSimplifiedString() + ", ";
        }

        message += "], assignmentWeightValid=" +
                isAssignmentWeightValid() + "}";

        return message;
    }

    /**
     * updates the course name in title case format
     * @param courseName
     */
    public void setCourseName(String courseName) {
        this.courseName = Util.toTitleCase(courseName);
    }
}

