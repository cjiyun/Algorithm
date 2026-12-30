import java.util.*;

class Solution {
    private int N;
    private List<List<int[]>> pipes;
    
    public int solution(int n, int infection, int[][] edges, int k) {
        this.N = n;
        this.pipes = new ArrayList<>();
        
        for (int i = 0; i <= n; i++) {
            pipes.add(new ArrayList<>());
        }
        
        for (int[] e : edges) {
            pipes.get(e[0]).add(new int[]{e[1], e[2]});
            pipes.get(e[1]).add(new int[]{e[0], e[2]});
        }
        
        boolean[] infected = new boolean[n + 1];
        infected[infection] = true;
        
        return dfs(infected, 1, k);
    }
    
    private int dfs(boolean[] inf, int cnt, int k) {
        if (k == 0 || cnt == N) {
            return cnt;
        }
        
        int ans = cnt;
        
        for (int type = 1; type <= 3; type++) {
            boolean[] n = inf.clone();
            int added = bfs(n, type);
            
            if (added == 0) continue;
            
            ans = Math.max(ans, dfs(n, cnt + added, k - 1));
        }
        
        return ans;
    }
    
    private int bfs(boolean[] inf, int type) {
        Queue<Integer> q = new ArrayDeque<>();
        int added = 0;
        
        for (int i = 1; i <= N; i++) {
            if (inf[i]) {
                q.offer(i);
            }
        }
        
        while(!q.isEmpty()) {
            int cur = q.poll();
            
            for (int[] p : pipes.get(cur)) {
                int n = p[0];
                int t = p[1];
                
                if (t != type || inf[n]) continue;
                
                inf[n] = true;
                added++;
                q.offer(n);
            }
        }
        
        return added;
    }
}