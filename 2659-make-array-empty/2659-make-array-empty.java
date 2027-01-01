class Solution {
    public long countOperationsToEmptyArray(int[] nums) {
        int n = nums.length;
        Integer[] idx = new Integer[n];

        for (int i = 0; i < n; i++) {
            idx[i] = i;
        }

        Arrays.sort(idx, new Comparator<Integer>() {
            public int compare(Integer a, Integer b) {
                return Integer.compare(nums[a], nums[b]);
            }
        });

        long ans = n;

        for (int i = 1; i < n; i++) {
            if (idx[i] < idx[i - 1]) {
                ans += n - i;
            }
        }

        return ans;
    }
}