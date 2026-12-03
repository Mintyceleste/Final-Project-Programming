package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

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
    }

    public boolean isAssignmentWeightValid() {

        double total = 0;

        for (Assignment assignment : assignments) {
            total += assignment.getWeight();
        }

        return Math.abs(total - 100) < 0.0001;
    }

    public boolean registerStudent(Student student) {
        if (registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);

        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }

        return true;
    }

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

    public boolean addAssignment(String assignmentName, double weight) {

        Assignment assignment = new Assignment(Util.toTitleCase(assignmentName), weight);

        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }

        assignments.add(assignment);

        return true;
    }

    public void generateScores() {

        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }

        calcStudentsAverage();
    }

    public void displayScores() {

        System.out.println("Course: " + courseName + "(" + courseId + ")");

        System.out.printf("%-20s", "");

        for (Assignment assignment : assignments) {
            System.out.printf("%10s", assignment.getAssignmentName());
        }

        System.out.println();

        for (int i = 0; i < registeredStudents.size(); i++) {

            Student student = registeredStudents.get(i);

            System.out.printf("%-20s", student.getStudentName());

            for (Assignment assignment : assignments) {

                Integer score = assignment.getScores().get(i);

                System.out.printf("%-20s", "Average");

                for (Assignment assignment : assignments) {
                    System.out.printf("%10.0f",
                            assignment.calcAssignmentAvg());
                }

            }
            }

    }

}