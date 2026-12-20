class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long maxSum = 0, minSum = 0;
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i <= n; i++) {
            while (!st.isEmpty() && (i == n || nums[st.peek()] < nums[i])) {
                int mid = st.pop();
                int left = st.isEmpty() ? -1 : st.peek();
                maxSum += (long) nums[mid] * (mid - left) * (i - mid);
            }
            if (i < n) st.push(i);
        }

        st.clear();

        for (int i = 0; i <= n; i++) {
            while (!st.isEmpty() && (i == n || nums[st.peek()] > nums[i])) {
                int mid = st.pop();
                int left = st.isEmpty() ? -1 : st.peek();
                minSum += (long) nums[mid] * (mid - left) * (i - mid);
            }
            if (i < n) st.push(i);
        }

        return maxSum - minSum;
    }
}