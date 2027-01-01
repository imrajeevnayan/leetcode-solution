class Solution {
    public List<List<Integer>> highestRankedKItems(int[][] grid, int[] pricing, int[] start, int k) {
        int m = grid.length, n = grid[0].length;
        List<List<Integer>> ans = new ArrayList<>();

        boolean[][] visited = new boolean[m][n];

        Queue<int[]> q = new LinkedList<>();

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            new Comparator<int[]>() {
                public int compare(int[] a, int[] b) {
                    for (int i = 0; i < 4; i++) {
                        if (a[i] != b[i])
                            return Integer.compare(a[i], b[i]);
                    }
                    return 0;
                }
            }
        );

        q.offer(new int[]{start[0], start[1], 0});
        visited[start[0]][start[1]] = true;

        int[][] dir = {{1,0}, {-1,0}, {0,1}, {0,-1}};

        while (!q.isEmpty()) {
            int[] cur = q.poll();

            int r = cur[0], c = cur[1], d = cur[2];

            if (grid[r][c] >= pricing[0] && grid[r][c] <= pricing[1]) {
                pq.offer(new int[]{d, grid[r][c], r, c});
            }

            for (int[] a : dir) {
                int nr = r + a[0];
                int nc = c + a[1];

                if (nr >= 0 && nr < m && nc >= 0 && nc < n
                    && !visited[nr][nc] && grid[nr][nc] != 0) {

                    visited[nr][nc] = true;
                    q.offer(new int[]{nr, nc, d + 1});
                }
            }
        }

        while (k-- > 0 && !pq.isEmpty()) {
            int[] item = pq.poll();
            ans.add(Arrays.asList(item[2], item[3]));
        }

        return ans;
    }
}