package hw5;

public class IterativeFibonacci {
    /**
     * Time complexity: O(n)
     * Space complexity: O(1)
     */
    public static long fibonacci(int n) {
        if (n <= 1) {
            return n;
        }
        
        long prev = 0;
        long current = 1;
        long next;
        
        for (int i = 2; i <= n; i++) {
            next = prev + current;
            prev = current;
            current = next;
        }
        
        return current;
    }
}
