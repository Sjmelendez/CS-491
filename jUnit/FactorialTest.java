import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FactorialTest {

    // Equivalence Partitioning

    @Test
    public void testC1() {
        assertThrows(IllegalArgumentException.class,
                () -> Factorial.factorial(-25));
    }

    @Test
    public void testC2() {
        assertEquals(120, Factorial.factorial(5));
    }

    @Test
    public void testC3() {
        assertThrows(IllegalArgumentException.class,
                () -> Factorial.factorial(123));
    }

    // Boundary Value Analysis

    @Test
    public void testZero() {
        assertEquals(1, Factorial.factorial(0));
    }

    @Test
    public void testTwelve() {
        assertEquals(479001600, Factorial.factorial(12));
    }

    @Test
    public void testNegativeOne() {
        assertThrows(IllegalArgumentException.class,
                () -> Factorial.factorial(-1));
    }

    @Test
    public void testOne() {
        assertEquals(1, Factorial.factorial(1));
    }

    @Test
    public void testEleven() {
        assertEquals(39916800, Factorial.factorial(11));
    }

    @Test
    public void testThirteen() {
        assertThrows(IllegalArgumentException.class,
                () -> Factorial.factorial(13));
    }
}