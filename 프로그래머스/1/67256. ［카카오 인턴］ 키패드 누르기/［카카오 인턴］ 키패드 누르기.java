import java.util.Set;
import java.util.Map;
import static java.util.Map.entry;

class Solution {
    public String solution(int[] numbers, String hand) {
        StringBuilder ans = new StringBuilder();
        Map<Integer, int[]> pos = Map.ofEntries(
            entry(1, new int[]{0, 0}), entry(2, new int[]{0, 1}), entry(3, new int[]{0, 2}),
            entry(4, new int[]{1, 0}), entry(5, new int[]{1, 1}), entry(6, new int[]{1, 2}),
            entry(7, new int[]{2, 0}), entry(8, new int[]{2, 1}), entry(9, new int[]{2, 2}),
            entry(10, new int[]{3, 0}), entry(0, new int[]{3, 1}), entry(12, new int[]{3, 2})
        );
        
        int l = 10, r = 12;
        
        for (int n : numbers) {
            if (Set.of(1, 4, 7).contains(n)) {
                ans.append('L');
                l = n;
                continue;
            }
            
            if (Set.of(3, 6, 9).contains(n)) {
                ans.append('R');
                r = n;
                continue;
            }
            
            int dl = Math.abs(pos.get(l)[0] - pos.get(n)[0]) + Math.abs(pos.get(l)[1] - pos.get(n)[1]);
            int dr = Math.abs(pos.get(r)[0] - pos.get(n)[0]) + Math.abs(pos.get(r)[1] - pos.get(n)[1]);
            
            if (dl == dr) {
                if (hand.equals("right")) {
                    ans.append('R');
                    r = n;
                } else {
                    ans.append('L');
                    l = n;
                }
            } else if (dr < dl) {
                ans.append('R');
                r = n;
            } else {
                ans.append('L');
                l = n;
            }
        }
        
        return ans.toString();
    }
}