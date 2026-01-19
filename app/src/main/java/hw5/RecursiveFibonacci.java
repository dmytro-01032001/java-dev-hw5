package hw5;

public class RecursiveFibonacci {
    /**
     * Time complexity: O(2^n)
     * Space complexity: O(n) - stack of calls
     */
    public static long fibonacci(int n) {
        if (n <= 1) {
            return n;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
}
