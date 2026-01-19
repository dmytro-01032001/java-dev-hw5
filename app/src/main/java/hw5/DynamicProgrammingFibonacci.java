package hw5;

import java.util.HashMap;
import java.util.Map;

public class DynamicProgrammingFibonacci {
    
    private Map<Integer, Long> memo = new HashMap<>();
    
    /**
     * Memoization (Top-Down DP)
     * Time complexity: O(n)
     * Space complexity: O(n)
     */
    public long fibonacci(int n) {
        if (n <= 1) {
            return n;
        }
        
        if (memo.containsKey(n)) {
            return memo.get(n);
        }
        
        long result = fibonacci(n - 1) + fibonacci(n - 2);
        memo.put(n, result);
        return result;
    }
}