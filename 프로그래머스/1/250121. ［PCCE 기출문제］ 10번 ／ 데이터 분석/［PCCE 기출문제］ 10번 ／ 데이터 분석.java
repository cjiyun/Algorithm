import java.util.Map;
import java.util.Arrays;
import java.util.Comparator;

class Solution {
    public int[][] solution(int[][] data, String ext, int val_ext, String sort_by) {
        Map<String, Integer> col = Map.of("code", 0, "date", 1, "maximum", 2, "remain", 3);
        
        return Arrays.stream(data)
            .filter(d -> d[col.get(ext)] < val_ext)
            .sorted(Comparator.comparingInt(a -> a[col.get(sort_by)]))
            .toArray(int[][]::new);
    }
}