

public class FactorialTest {

    public static void main(String[] args) {

        // Equivalence partitioning
        test(-25, "IllegalArgumentException");
        test(5, "120");
        test(123, "IllegalArgumentException");

        // Boundary value testing
        test(0, "1");
        test(12, "479001600");
        test(-1, "IllegalArgumentException");
        test(1, "1");
        test(11, "39916800");
        test(13, "IllegalArgumentException");
    }

    public static void test(int n, String expected) {
        String actual;

        try {
            actual = String.valueOf(Factorial.factorial(n));
        } catch (IllegalArgumentException e) {
            actual = "IllegalArgumentException";
        }

        System.out.println("Input: " + n);
        System.out.println("Expected: " + expected);
        System.out.println("Actual: " + actual);

        if (expected.equals(actual)) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }

        System.out.println();
    }
}