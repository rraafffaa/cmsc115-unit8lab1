import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class Task3Test {

    @Test
    void inclusiveRange() {
        assertEquals(15, BuggyProgram.sumRange(1, 5));
    }

    @Test
    void singleValue() {
        assertEquals(7, BuggyProgram.sumRange(7, 7));
    }

    @Test
    void negativeToPositive() {
        assertEquals(0, BuggyProgram.sumRange(-3, 3));
    }

    @Test
    void reversedBounds() {
        assertEquals(15, BuggyProgram.sumRange(5, 1));
    }
}
