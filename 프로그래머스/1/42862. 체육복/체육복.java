class Solution {
    public int solution(int n, int[] lost, int[] reserve) {
        int[] clothes = new int[n + 2];
        int ans = 0;
        
        for (int i : lost) {
            clothes[i]--;
        }
        
        for (int i : reserve) {
            clothes[i]++;
        }
        
        for (int i = 1; i <= n; i++) {
            if (clothes[i] != -1) {
                ans++;
                continue;
            }
            
            if (clothes[i - 1] == 1) {
                clothes[i - 1]--;
                clothes[i]++;
                ans++;
            } else if (clothes[i + 1] == 1) {
                clothes[i + 1]--;
                clothes[i]++;
                ans++;
            }
        }
        
        return ans;
    }
}