import java.util.*;

class Solution {
    public int solution(int n, int[][] wires) {
        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] wire : wires) {
            adj.get(wire[0]).add(wire[1]);
            adj.get(wire[1]).add(wire[0]);
        }

        int ans = n;

        for (int[] wire : wires) {
            int cnt = bfs(adj, n, wire[0], wire[1]);
            ans = Math.min(ans, Math.abs(n - 2 * cnt));
        }

        return ans;
    }

    private int bfs(List<List<Integer>> adj, int n, int a, int b) {
        boolean[] v = new boolean[n + 1];
        Queue<Integer> q = new ArrayDeque<>();

        q.offer(1);
        v[1] = true;

        int cnt = 1;

        while (!q.isEmpty()) {
            int cur = q.poll();

            for (int nxt : adj.get(cur)) {
                if ((cur == a && nxt == b) ||
                    (cur == b && nxt == a)) {
                    continue;
                }

                if (v[nxt]) continue;

                v[nxt] = true;
                q.offer(nxt);
                cnt++;
            }
        }

        return cnt;
    }
}