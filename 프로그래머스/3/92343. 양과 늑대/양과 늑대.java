class Solution {
    private int[] info;
    private int[][] edges;
    private boolean[] v;
    private int ans;
    
    public int solution(int[] info, int[][] edges) {
        this.info = info;
        this.edges = edges;
        this.v = new boolean[1 << info.length];
        this.ans = 1;
        
        dfs(1, 1, 0);
        
        return ans;
    }
    
    private void dfs(int mask, int s, int w) {
        if (v[mask]) return;
        v[mask] = true;
        
        ans = Math.max(ans, s);
        
        for (int[] e : edges) {
            int p = e[0];
            int c = e[1];
            
            if ((mask & (1 << p)) == 0 || (mask & (1 << c)) != 0) continue;
            
            int ns = s + (info[c] == 0 ? 1 : 0);
            int nw = w + (info[c] == 1 ? 1 : 0);
            
            if (ns <= nw) continue;
            
            dfs(mask | (1 << c), ns, nw);
        }
    }
}