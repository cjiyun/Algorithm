import java.util.*;

class Solution {
    public String[] solution(String[][] tickets) {
        Arrays.sort(tickets, (a, b) -> a[1].compareTo(b[1]));
        
        boolean[] visited = new boolean[tickets.length];
        List<String> routes = new ArrayList<>();
        
        routes.add("ICN");
        dfs("ICN", tickets, visited, routes);
        
        return routes.toArray(new String[0]);
    }
    
    private boolean dfs(String cur, String[][]t, boolean[] v, List<String> r) {
        if (r.size() == t.length + 1) {
            return true;
        }
        
        for (int i = 0; i < t.length; i++) {
            if (v[i] || !t[i][0].equals(cur)) continue;
            
            v[i] = true;
            r.add(t[i][1]);
            
            if (dfs(t[i][1], t, v, r)) {
                return true;
            }
            
            v[i] = false;
            r.remove(r.size() - 1);
        }
        
        return false;
    }
}