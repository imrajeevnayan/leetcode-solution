class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) set.add(num);

        int maxLen = 0;

        for (int num : nums) {
            if (!set.remove(num)) continue;

            int count = 1;
            int left = num, right = num;

            while (left != Integer.MIN_VALUE && set.remove(left - 1)) {
                left--;
                count++;
            }

            while (right != Integer.MAX_VALUE && set.remove(right + 1)) {
                right++;
                count++;
            }

            maxLen = Math.max(maxLen, count);
        }

        return maxLen;
    }
}