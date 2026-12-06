class Solution {

    Map<Integer, Deque<Integer>> graph = new HashMap<>();
    List<Integer> path = new ArrayList<>();

    private void dfs(int node) {

        Deque<Integer> neighbors = graph.get(node);

        while (neighbors != null && !neighbors.isEmpty()) {
            int next = neighbors.pollFirst();
            dfs(next);
        }

        path.add(node);
    }

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> indegree = new HashMap<>();
        Map<Integer, Integer> outdegree = new HashMap<>();

        for (int[] p : pairs) {

            int u = p[0];
            int v = p[1];

            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).offer(v);

            outdegree.put(u, outdegree.getOrDefault(u, 0) + 1);
            indegree.put(v, indegree.getOrDefault(v, 0) + 1);

            indegree.putIfAbsent(u, indegree.getOrDefault(u, 0));
            outdegree.putIfAbsent(v, outdegree.getOrDefault(v, 0));
        }

        int start = pairs[0][0];

        for (int node : outdegree.keySet()) {
            if (outdegree.getOrDefault(node, 0)
                    - indegree.getOrDefault(node, 0) == 1) {

                start = node;
                break;
            }
        }

        dfs(start);

        Collections.reverse(path);

        int n = pairs.length;
        int[][] ans = new int[n][2];

        for (int i = 0; i < n; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }
}