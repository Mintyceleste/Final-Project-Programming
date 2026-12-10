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
        double expected = (87 + 85 + 90) / 3.0;
        double result = assignment.calcAssignmentAvg();
        Assertions.assertEquals(expected, result);
    }


    @Test
    void testToString() {
        Assignment assignment = new Assignment("Test", 50);
        String expected = "Assignment{assignmentId='" +
                assignment.getAssignmentId() +
                "', assignmentName='Test', weight=50.0}";
        String result = assignment.toString();
        Assertions.assertEquals(expected, result);
    }
}
