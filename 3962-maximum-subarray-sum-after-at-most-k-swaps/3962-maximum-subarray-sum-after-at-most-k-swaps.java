import java.util.*;

class Solution {
    int n;
    int[] values;

    class Fenwick {
        int[] count;
        long[] sum;

        Fenwick(int n) {
            count = new int[n + 1];
            sum = new long[n + 1];
        }

        void add(int i, int val, int delta) {
            for (int x = i; x < count.length; x += x & -x) {
                count[x] += delta;
                sum[x] += (long) val * delta;
            }
        }

        int kth(int k) {
            int pos = 0;
            int bit = Integer.highestOneBit(count.length - 1);

            while (bit > 0) {
                int next = pos + bit;
                if (next < count.length && count[next] < k) {
                    k -= count[next];
                    pos = next;
                }
                bit >>= 1;
            }
            return pos + 1;
        }

        long smallestSum(int k) {
            if (k == 0) return 0;

            int pos = kth(k);
            long res = 0;
            int remaining = k;

            for (int i = pos - 1; i > 0; i -= i & -i) {
                res += sum[i];
                remaining -= count[i];
            }

            return res + (long) remaining * values[pos - 1];
        }
    }

    public long maxSum(int[] nums, int k) {
        n = nums.length;

        values = nums.clone();
        Arrays.sort(values);

        Fenwick inside = new Fenwick(n);
        Fenwick outside = new Fenwick(n);

        int[] idx = new int[n];
        long total = 0;

        for (int i = 0; i < n; i++) {
            idx[i] = Arrays.binarySearch(values, nums[i]) + 1;
            outside.add(idx[i], nums[i], 1);
            total += nums[i];
        }

        long ans = Long.MIN_VALUE;

        for (int left = 0; left < n; left++) {
            long sum = 0;

            for (int right = left; right < n; right++) {
                int x = nums[right];
                int p = idx[right];

                outside.add(p, x, -1);
                inside.add(p, x, 1);
                sum += x;

                int len = right - left + 1;
                int limit = Math.min(k, Math.min(len, n - len));

                int low = 0, high = limit;

                while (low < high) {
                    int mid = (low + high + 1) / 2;

                    int a = inside.kth(mid);
                    int b = outside.kth(n - len - mid + 1);

                    if (values[b - 1] > values[a - 1]) {
                        low = mid;
                    } else {
                        high = mid - 1;
                    }
                }

                int swaps = low;

                long gain = outside.smallestSum(n - len)
                          - outside.smallestSum(n - len - swaps)
                          - inside.smallestSum(swaps);

                ans = Math.max(ans, sum + gain);
            }

            for (int right = left; right < n; right++) {
                outside.add(idx[right], nums[right], 1);
                inside.add(idx[right], nums[right], -1);
            }
        }

        return ans;
    }
}