class Solution {

    int ans = 0;
    int[] visited;
    int[] values;
    List<int[]>[] graph;

    public int maximalPathQuality(int[] values, int[][] edges, int maxTime) {

        this.values = values;

        int n = values.length;

        graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        // Build graph
        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];
            int time = edge[2];

            graph[u].add(new int[]{v, time});
            graph[v].add(new int[]{u, time});
        }

        visited = new int[n];

        visited[0] = 1;

        dfs(0, 0, values[0], maxTime);

        return ans;
    }

    public void dfs(int node, int time, int score, int maxTime) {

        // Update answer only when we return to node 0
        if (node == 0) {
            ans = Math.max(ans, score);
        }

        // Explore neighbours
        for (int[] next : graph[node]) {

            int neighbour = next[0];
            int travelTime = next[1];

            // Check time limit
            if (time + travelTime > maxTime) {
                continue;
            }

            // Add value only on first visit
            if (visited[neighbour] == 0) {
                score += values[neighbour];
            }

            visited[neighbour]++;

            dfs(neighbour, time + travelTime, score, maxTime);

            // Backtracking
            visited[neighbour]--;

            if (visited[neighbour] == 0) {
                score -= values[neighbour];
            }
        }
    }
}