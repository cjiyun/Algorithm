class Solution {
    public long solution(int n, int[] times) {
        long left = 1;
        long right = (long) n * times[0];
        
        for (int t : times) {
            right = Math.max(right, (long) n * t);
        }
        
        while (left < right) {
            long mid = (left + right) / 2;
            long cnt = 0;
            
            for (int t : times) {
                cnt += mid / t;
                if (cnt >= n) break;
            }
            
            if (cnt >= n) right = mid;
            else left = mid + 1;
        }
        
        return left;
    }
}