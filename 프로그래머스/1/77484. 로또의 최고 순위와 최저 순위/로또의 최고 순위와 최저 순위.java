import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

class Solution {
    public int[] solution(int[] lottos, int[] win_nums) {
        Set<Integer> win = Arrays.stream(win_nums)
            .boxed().collect(Collectors.toSet());
        
        long match = Arrays.stream(lottos)
            .filter(win::contains)
            .count();
        
        long z = Arrays.stream(lottos)
            .filter(n -> n == 0)
            .count();
        
        return new int[]{(int) Math.min(7 - match - z, 6), (int) Math.min(7 - match, 6)};
    }
}