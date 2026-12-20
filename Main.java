
import org.junit.Test;
import static org.junit.Assert.*;

public class Main {

    // Application code
    public static int add(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    // Automated test cases
    public static class TestCalculator {

        @Test
        public void testAdd() {
            assertEquals(40, add(20, 20));
        }

        @Test
        public void testSubtract() {
            assertEquals(20, subtract(30, 10));
        }

        @Test
        public void testMultiply() {
            assertEquals(20, multiply(5, 4));
        }
    }

    // Main application
    public static void main(String[] args) {

        System.out.println("Student Calculator Application");

        System.out.println("Addition: " + add(20, 20));
        System.out.println("Subtraction: " + subtract(30, 10));
        System.out.println("Multiplication: " + multiply(5, 4));

    }
}
