import org.example.Assignment;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.ArrayList;

public class AssignmentTest {

    @Test
    void testCalcAssignmentAvg_valid() {
        Assignment assignment = new Assignment("Worksheet 1", 10);
        assignment.setScores(Arrays.asList(87, 85, 90));
        double expected = 87.33;
        double result = assignment.calcAssignmentAvg();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testGenerateRandomScore_valid() {
        Assignment assignment = new Assignment("Exam 1", 20);
        assignment.setScores(Arrays.asList(null, null, null));
        assignment.generateRandomScore();
        Assertions.assertEquals(3, assignment.getScores().size());
        Assertions.assertNotNull(assignment.getScores().get(0));
    }

    @Test
    void testCalcAssignmentAvg_empty() {
        Assignment assignment = new Assignment("Assignment",20 );
        assignment.setScores(new ArrayList<>());
        double expected = 0.0;
        double result = assignment.calcAssignmentAvg();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testGenerateRandomScore_empty() {
        Assignment assignment = new Assignment("Exam 2", 50);
        assignment.setScores(new ArrayList<>());
        assignment.generateRandomScore();
        Assertions.assertEquals(0, assignment.getScores().size());
    }
}
