class Solution {

    public int minScore(int n, int[][] roads) {

        List<int[]>[] graph = new ArrayList[n + 1];

        for (int i = 1; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }

        // Build graph
        for (int[] road : roads) {

            int a = road[0];
            int b = road[1];
            int distance = road[2];

            graph[a].add(new int[]{b, distance});
            graph[b].add(new int[]{a, distance});
        }

        boolean[] visited = new boolean[n + 1];

        Queue<Integer> queue = new LinkedList<>();

        queue.add(1);
        visited[1] = true;

        int ans = Integer.MAX_VALUE;

        while (!queue.isEmpty()) {

            int node = queue.poll();

            for (int[] next : graph[node]) {

                int neighbour = next[0];
                int distance = next[1];

                ans = Math.min(ans, distance);

                if (!visited[neighbour]) {

                    visited[neighbour] = true;
                    queue.add(neighbour);
                }
            }
        }

        return ans;
    }
}