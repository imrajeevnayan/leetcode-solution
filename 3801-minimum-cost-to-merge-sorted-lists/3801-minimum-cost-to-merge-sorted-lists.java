import java.util.*;

class Solution {
    public long minMergeCost(int[][] lists) {
        int n = lists.length, size = 1 << n;
        int[] len = new int[size];
        int[] median = new int[size];

        for (int mask = 1; mask < size; mask++) {
            List<Integer> arr = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    for (int x : lists[i]) {
                        arr.add(x);
                    }
                }
            }

            Collections.sort(arr);
            len[mask] = arr.size();
            median[mask] = arr.get((arr.size() - 1) / 2);
        }

        long[] dp = new long[size];
        Arrays.fill(dp, Long.MAX_VALUE);

        for (int i = 0; i < n; i++) {
            dp[1 << i] = 0;
        }

        for (int mask = 1; mask < size; mask++) {
            if (Integer.bitCount(mask) == 1) continue;

            for (int sub = (mask - 1) & mask;
                 sub > 0;
                 sub = (sub - 1) & mask) {

                int other = mask ^ sub;

                long cost = dp[sub] + dp[other]
                        + len[mask]
                        + Math.abs((long) median[sub] - median[other]);

                dp[mask] = Math.min(dp[mask], cost);
            }
        }

        return dp[size - 1];
    }
}