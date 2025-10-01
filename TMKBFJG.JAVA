/**
 * FibonacciCalculator.java
 * This class demonstrates a simple recursive method to calculate the Nth Fibonacci number.
 * It contains a deliberate compilation error for testing purposes.
 */
public class FibonacciCalculator {

    // Main method to test the functionality
    public static void main(String[] args) {
        int n = 7;
        System.out.println("Calculating Fibonacci for n = " + n);
        try {
            long result = calculateFibonacci(n);
            System.out.println("The " + n + "th Fibonacci number is: " + result);
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    /**
     * Recursively calculates the Nth Fibonacci number.
     * F(n) = F(n-1) + F(n-2)
     *
     * @param n The position in the Fibonacci sequence (must be non-negative).
     * @return The Nth Fibonacci number.
     */
    public static long calculateFibonacci(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Fibonacci sequence is not defined for negative indices.");
        }

        // --- DELIBERATE ERROR IS HERE (Line 27) ---
        // ISSUE: Using '=' (assignment) instead of '==' (comparison) in the if condition.
        // This will result in a compiler error because Java expects a boolean result for the condition.
        if (n = 0) { // Should be: if (n == 0) or if (n <= 1)
            return 0;
        } 
        
        if (n == 1) {
            return 1;
        }

        // Recursive step
        return calculateFibonacci(n - 1) + calculateFibonacci(n - 2);
    }
}
