
public class Main {

    // Application code
    static int add(int a, int b) {
        return a + b;
    }

    static int subtract(int a, int b) {
        return a - b;
    }

    static int multiply(int a, int b) {
        return a * b;
    }

    // Automated test cases
    static void testAdd() {
        if (add(20, 20) == 40)
            System.out.println("Addition Test: PASSED");
        else
            System.out.println("Addition Test: FAILED");
    }

    static void testSubtract() {
        if (subtract(30, 10) == 20)
            System.out.println("Subtraction Test: PASSED");
        else
            System.out.println("Subtraction Test: FAILED");
    }

    static void testMultiply() {
        if (multiply(5, 4) == 20)
            System.out.println("Multiplication Test: PASSED");
        else
            System.out.println("Multiplication Test: FAILED");
    }

    // Main application
    public static void main(String[] args) {

        System.out.println("Student Calculator Application");

        System.out.println("Addition: " + add(20, 20));
        System.out.println("Subtraction: " + subtract(30, 10));
        System.out.println("Multiplication: " + multiply(5, 4));

        System.out.println("\nExecuting Automated Tests...\n");

        testAdd();
        testSubtract();
        testMultiply();
    }
}
