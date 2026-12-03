import org.example.Course;
import org.example.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StudentTest {

    @Test
    void testRegisterCourse_valid() {
        Student student = new Student("Mike Smith", Student.Gender.MALE, address, department);
        Course course = new Course("Programming 4", 3.0, department);
        boolean expected = true;
        boolean result = student.registerCourse(course);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testRegisterCourse_duplicate() {
        Student student = new Student("Sara Parker", Student.Gender.FEMALE, address, department);
        Course course = new Course("Physics", 3.0, department);
        student.registerCourse(course);
        boolean expected = false;
        boolean result = student.registerCourse(course);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testDropCourse_valid() {
        Student student = new Student("Elizabeth Kim", Student.Gender.FEMALE, address, department);
        Course course = new Course("Calculus 1", 3.0, department);
        student.registerCourse(course);
        boolean expected = true;
        boolean result = student.dropCourse(course);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testDropCourse_notRegistered() {
        Student student = new Student("John Doe", Student.Gender.MALE, address, department);
        Course course = new Course("Calculus 2", 3.0, department);
        boolean expected = false;
        boolean result = student.dropCourse(course);
        Assertions.assertEquals(expected, result);
    }
}
