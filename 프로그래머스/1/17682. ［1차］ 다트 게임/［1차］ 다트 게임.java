class Solution {
    public int solution(String dartResult) {
        int[] s = new int[3];
        int round = -1;
        
        for (int i = 0; i < dartResult.length(); i++) {
            char c = dartResult.charAt(i);
            
            if (Character.isDigit(c)) {
                round++;
                
                if (c == '1' && i + 1 < dartResult.length() && dartResult.charAt(i + 1) == '0') {
                    s[round] = 10;
                    i++;
                } else {
                    s[round] = c - '0';
                }
            } else if (c == 'D') {
                s[round] *= s[round];
            } else if (c == 'T') {
                s[round] *= s[round] * s[round];
            } else if (c == '*') {
                s[round] *= 2;
                
                if (round > 0) {
                    s[round - 1] *= 2;
                }
            } else if (c == '#') {
                s[round] *= -1;
            }
        }
        
        return s[0] + s[1] + s[2];
    }
}