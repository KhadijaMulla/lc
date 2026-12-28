class Solution {

    List<Integer>[] graph;
    boolean[] visited;

    public int countCompleteComponents(int n, int[][] edges) {

        graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        // Build graph
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            graph[u].add(v);
            graph[v].add(u);
        }

        visited = new boolean[n];

        int ans = 0;

        for (int i = 0; i < n; i++) {

            if (!visited[i]) {

                int[] result = dfs(i);

                int nodes = result[0];
                int degree = result[1];

                if (degree == nodes * (nodes - 1)) {
                    ans++;
                }
            }
        }

        return ans;
    }

    public int[] dfs(int node) {

        visited[node] = true;

        int nodes = 1;
        int degree = graph[node].size();

        for (int neighbour : graph[node]) {

            if (!visited[neighbour]) {

                int[] result = dfs(neighbour);

                nodes += result[0];
                degree += result[1];
            }
        }

        return new int[]{nodes, degree};
    }
}