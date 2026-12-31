class Solution {
    public int scoreOfParentheses(String s) {
        int score = 0;
        int depth = 0;
        
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                // Opening bracket → depth badhao
                depth++;
            } else {
                // Closing bracket → depth kam karo
                depth--;
                
                // Agar pichla char '(' tha → matlab "()" pair mila
                // Is pair ka contribution = 2^depth
                if (s.charAt(i - 1) == '(') {
                    score += (1 << depth);
                }
            }
        }
        
        return score;
    }
}