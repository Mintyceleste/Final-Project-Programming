import org.example.util.Util;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class UtilTest {
    @Test
    void testToTitleCase_regular() {
        String str = "computer science";
        String expected = "Computer Science";
        String result = Util.toTitleCase(str);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_multipleWords() {
        String str = "yay i am done school";
        String expected = "Yay I Am Done School";
        String result = Util.toTitleCase(str);

        Assertions.assertEquals(expected, result);
    }
}
