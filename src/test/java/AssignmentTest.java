import org.example.Assignment;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.Arrays;

public class AssignmentTest {

    @Test
    void testCalcAssignmentAvg_valid() {
        Assignment assignment = new Assignment("Worksheet 1", 10);
        assignment.setScores(Arrays.asList(87, 85, 90));
        double expected = (87 + 85 + 90) / 3.0;
        double result = assignment.calcAssignmentAvg();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCalcAssignmentAvg_largeNum() {
        Assignment assignment = new Assignment("Exam", 50);
        assignment.setScores(Arrays.asList(100, 100, 100));
        double expected = (100 + 100 + 100) / 3.0;
        double result = assignment.calcAssignmentAvg();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCalcAssignmentAvg_zero() {
        Assignment assignment = new Assignment("Exam", 50);
        assignment.setScores(Arrays.asList(0, 0, 0));
        double expected = (0 + 0 + 0) / 3.0;
        double result = assignment.calcAssignmentAvg();
        Assertions.assertEquals(expected, result);
    }

}
