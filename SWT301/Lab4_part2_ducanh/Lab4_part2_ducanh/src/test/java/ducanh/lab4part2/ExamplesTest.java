package ducanh.lab4part2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ExamplesTest {
    @Test
    void offByOneFixedWorks() {
        int sum = OffByOneExample_Fixed.sum(new int[]{1,2,3});
        assertEquals(6, sum);
    }

    @Test
    void nullPointerFixedWorks() {
        assertEquals(0, NullPointerExample_Fixed.getNameLength(null));
        assertEquals(4, NullPointerExample_Fixed.getNameLength("John"));
    }

    @Test
    void codeSmellFixedWorks() {
        assertEquals("GOOD", CodeSmellExample_Fixed.describeScore(95));
        assertEquals("AVERAGE", CodeSmellExample_Fixed.describeScore(80));
        assertEquals("BAD", CodeSmellExample_Fixed.describeScore(10));
    }
}
