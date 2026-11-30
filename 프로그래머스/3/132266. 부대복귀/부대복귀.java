import java.util.*;

class Solution {
    public int[] solution(int n, int[][] roads, int[] sources, int destination) {
        List<List<Integer>> adj = new ArrayList<>();
        
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        
        for (int[] r : roads) {
            adj.get(r[0]).add(r[1]);
            adj.get(r[1]).add(r[0]);
        }
        
        Queue<Integer> q = new ArrayDeque<>();
        int[] dist = new int[n + 1];

        q.offer(destination);
        Arrays.fill(dist, -1);
        dist[destination] = 0;
        
        while (!q.isEmpty()) {
            int cur = q.poll();
            
            for (int nxt : adj.get(cur)) {
                if (dist[nxt] != -1) continue;
                
                q.offer(nxt);
                dist[nxt] = dist[cur] + 1;
            }
        }
        
        return Arrays.stream(sources)
            .map(s -> dist[s])
            .toArray();
    }
}