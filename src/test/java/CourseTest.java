import org.example.Address;
import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CourseTest {
    Address address = new Address(67, "Maple Ridge", "Ottawa", Address.Province.ON, "K7L3N6");
    Department department = new Department("Computer Science");

    @Test
    void testIsAssignmentWeightValid_valid() {
        Course course = new Course("Physics", 3.0, department);
        course.addAssignment("In-class-assignments", 20);
        course.addAssignment("Final Exam", 80);
        boolean expected = true;
        boolean result = course.isAssignmentWeightValid();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsAssignmentWeightValid_invalid() {
        Course course = new Course("Calculus", 3.5, department);
        course.addAssignment("Quiz", 15);
        course.addAssignment("exam1", 20);
        boolean expected = false;
        boolean result = course.isAssignmentWeightValid();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testRegisterStudent_valid() {
        Course course = new Course("Linear Algebra", 3.0, department);
        Student student = new Student("Samantha Apple", Student.Gender.FEMALE, address, department);
        boolean expected = true;
        boolean result = course.registerStudent(student);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCalcStudentsAverage_valid() {
        Course course = new Course("Math", 4.0, department);
        course.addAssignment("Homework", 10);
        course.addAssignment("Final Exam", 90);

        Student student = new Student("Nancy Andrews", Student.Gender.FEMALE, address, department);
        course.registerStudent(student);

        course.getAssignments().get(0).setScores(java.util.Arrays.asList(0, 80));
        course.getAssignments().get(1).setScores(java.util.Arrays.asList(0, 100));

        int[] expected = {98};
        int[] result = course.calcStudentsAverage();
        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void testCalcStudentsAverage_noStudents() {
        Course course = new Course("Business", 3.0, department);
        course.addAssignment("Assignments", 50);
        course.addAssignment("Exam", 50);

        int[] expected = {};
        int[] result = course.calcStudentsAverage();
        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void testAddAssignment_valid() {
        Course course = new Course("Programming", 3.0, department);
        boolean expected = true;
        boolean result = course.addAssignment("Labs", 30);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testGenerateScores_valid() {
        Course course = new Course("Art", 3.0, department);
        course.addAssignment("Class sketches", 50);
        course.addAssignment("Project", 50);

        Student student = new Student("Mia Maples", Student.Gender.FEMALE, address, department);
        course.registerStudent(student);

        course.generateScores();

        int expected = 1;
        int result = course.getAssignments().get(0).getScores().size();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testSetCourseName_valid() {
        Course course = new Course("Mathematics", 8.0, department);
        course.setCourseName("computer science and math");
        String expected = "Computer Science And Math";
        String result = course.getCourseName();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testGenerateScores_noStudents() {
        Course course = new Course("Astrophysics", 3.0, department);
        course.addAssignment("Diagrams", 50);
        course.addAssignment("Tests", 50);

        course.generateScores();

        Assertions.assertEquals(0, course.getRegisteredStudents().size());
    }
}

