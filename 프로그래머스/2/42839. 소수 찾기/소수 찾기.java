import java.util.*;

class Solution {
    public int solution(String numbers) {
        Set<Integer> primes = new HashSet<>();
        boolean[] v = new boolean[numbers.length()];
        
        dfs(primes, numbers, v, 0);
            
        return primes.size();
    }
    
    private boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        
        return true;
    }
    
    private void dfs(Set<Integer> p, String nums, boolean[] v, int cur) {
        if (isPrime(cur)) p.add(cur);
        
        for (int i = 0; i < nums.length(); i++) {
            if (v[i]) continue;
            
            v[i] = true;
            
            int nxt = cur * 10 + (nums.charAt(i) - '0');
            dfs(p, nums, v, nxt);
            
            v[i] = false;
        }
    }
}