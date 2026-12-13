class Solution {
    public int countNumbersWithUniqueDigits(int n) {
        if (n == 0) return 1;

        int[] dp = new int[11];

        dp[1] = 10;
        int ans = 10;

        int curr = 9;      // first digit choices
        int available = 9; // remaining digits

        for (int i = 2; i <= n && i <= 10; i++) {
            curr *= available;
            dp[i] = curr;
            ans += dp[i];
            available--;
        }

        return ans;
    }
}