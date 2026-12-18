class Solution {
    public int maxRemoval(int[] nums, int[][] queries) {
        Arrays.sort(queries, (a, b) -> Integer.compare(a[0], b[0]));

        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        int n = nums.length;
        int[] diff = new int[n + 1];

        int j = 0, count = 0, active = 0;

        for (int i = 0; i < n; i++) {
            active += diff[i];

            while (j < queries.length && queries[j][0] <= i) {
                pq.offer(queries[j][1]);
                j++;
            }

            while (active < nums[i]) {
                if (pq.isEmpty() || pq.peek() < i) return -1;
                

                int end = pq.poll();
                active++;
                count++;

                diff[end + 1]--;
            }
        }
        return queries.length - count;
    }
}