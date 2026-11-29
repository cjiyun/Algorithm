class Solution {
    boolean solution(String s) {
        int isCorrect = 0;
        
        for (char c : s.toCharArray()) {
            isCorrect += c == '(' ? 1 : -1;
            if (isCorrect < 0) {
                return false;
            }
        }
        
        return isCorrect == 0 ? true : false;
    }
}