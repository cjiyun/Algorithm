import java.util.*;

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        List<Integer> deploy = new ArrayList<>();
        int deployDay = 0;
        int cnt = 0;
        
        for (int i = 0; i < progresses.length; i++) {
            int days = (100 - progresses[i] + speeds[i] - 1) / speeds[i];
            
            if (days > deployDay) {
                if (cnt > 0) deploy.add(cnt);
                
                deployDay = days;
                cnt = 1;
            } else cnt++;
        }
        
        deploy.add(cnt);
        
        return deploy.stream()
            .mapToInt(Integer::intValue)
            .toArray();
    }
}