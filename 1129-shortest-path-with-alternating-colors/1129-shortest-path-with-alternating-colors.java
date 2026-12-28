class Solution {

    public int[] shortestAlternatingPaths(
        int n, int[][] redEdges, int[][] blueEdges) {

        List<int[]>[] graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        // Red edges = 0
        for (int[] edge : redEdges) {
            graph[edge[0]].add(new int[]{edge[1], 0});
        }

        // Blue edges = 1
        for (int[] edge : blueEdges) {
            graph[edge[0]].add(new int[]{edge[1], 1});
        }

        int[][] dist = new int[n][2];

        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], -1);
        }

        Queue<int[]> q = new LinkedList<>();

        // Start with both possible previous colours
        q.add(new int[]{0, 0});
        q.add(new int[]{0, 1});

        dist[0][0] = 0;
        dist[0][1] = 0;

        while (!q.isEmpty()) {

            int[] curr = q.poll();

            int node = curr[0];
            int color = curr[1];

            // Next edge must have opposite colour
            int nextColor = 1 - color;

            for (int[] next : graph[node]) {

                int neighbour = next[0];
                int edgeColor = next[1];

                if (edgeColor == nextColor &&
                    dist[neighbour][nextColor] == -1) {

                    dist[neighbour][nextColor] =
                        dist[node][color] + 1;

                    q.add(new int[]{neighbour, nextColor});
                }
            }
        }

        int[] ans = new int[n];

        for (int i = 0; i < n; i++) {

            int red = dist[i][0];
            int blue = dist[i][1];

            if (red == -1) {
                ans[i] = blue;
            } else if (blue == -1) {
                ans[i] = red;
            } else {
                ans[i] = Math.min(red, blue);
            }
        }

        return ans;
    }
}