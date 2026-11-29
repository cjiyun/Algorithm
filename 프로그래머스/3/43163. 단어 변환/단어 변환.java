import java.util.Arrays;
import java.util.Deque;
import java.util.ArrayDeque;

class Solution {
    public int solution(String begin, String target, String[] words) {
        if (!Arrays.asList(words).contains(target)) return 0;
        
        int n = words.length;
        record Pair(String word, Integer cnt) {}
        Deque<Pair> q = new ArrayDeque<>();
        q.offer(new Pair(begin, 0));
        
        boolean[] visited = new boolean[n];
        
        while (!q.isEmpty()) {
            Pair cur = q.poll();
            
            if (cur.word().equals(target)) return cur.cnt();
            
            for (int i = 0; i < n; i++) {
                if (visited[i] || !canConvert(cur.word(), words[i])) continue;
                
                visited[i] = true;
                q.offer(new Pair(words[i], cur.cnt() + 1));
            }
        }
        
        return 0;
    }
    
    private boolean canConvert(String w1, String w2) {
        int diff = 0;
        
        for (int i = 0; i < w1.length(); i++) {
            char c1 = w1.charAt(i);
            char c2 = w2.charAt(i);
                
            if (c1 != c2) diff++;
            if (diff > 1) return false;
        }
        
        return diff == 1;
    }
}