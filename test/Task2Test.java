import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class Task2Test {

    @Test
    void mixedValues() {
        assertEquals(12, BuggyProgram.sumEvenNumbers(new int[]{1, 2, 3, 4, 5, 6}));
    }

    @Test
    void noEvenNumbers() {
        assertEquals(0, BuggyProgram.sumEvenNumbers(new int[]{1, 3, 5}));
    }

    @Test
    void emptyArray() {
        assertEquals(0, BuggyProgram.sumEvenNumbers(new int[]{}));
    }

    @Test
    void negativeEvens() {
        assertEquals(-6, BuggyProgram.sumEvenNumbers(new int[]{-2, -4, -3}));
    }
}
