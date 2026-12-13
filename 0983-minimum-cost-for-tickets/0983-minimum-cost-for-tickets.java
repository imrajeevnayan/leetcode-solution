class Solution {
    public int mincostTickets(int[] days, int[] costs) {
        Integer[] dp = new Integer[days.length];
        return solve(0, days, costs, dp);
    }

    private int solve(int i, int[] days, int[] costs, Integer[] dp) {
        if (i >= days.length) return 0;
        if (dp[i] != null) return dp[i];
        

        // 1-day pass
        int cost1 = costs[0] + solve(i + 1, days, costs, dp);

        // 7-day pass
        int j = i;
        while (j < days.length && days[j] < days[i] + 7)  j++;
        
        int cost7 = costs[1] + solve(j, days, costs, dp);

        // 30-day pass
        j = i;
        while (j < days.length && days[j] < days[i] + 30) j++;
        
        int cost30 = costs[2] + solve(j, days, costs, dp);

        return dp[i] = Math.min(cost1, Math.min(cost7, cost30));
    }
}