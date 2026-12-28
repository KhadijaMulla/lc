class Solution {

    public long minimumWeight(int n, int[][] edges,
                              int src1, int src2, int dest) {

        List<int[]>[] graph = new ArrayList[n];
        List<int[]>[] reverse = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
            reverse[i] = new ArrayList<>();
        }

        // Build original and reversed graphs
        for (int[] e : edges) {

            int u = e[0];
            int v = e[1];
            int w = e[2];

            graph[u].add(new int[]{v, w});
            reverse[v].add(new int[]{u, w});
        }

        // Run Dijkstra three times
        long[] d1 = dijkstra(graph, src1);
        long[] d2 = dijkstra(graph, src2);
        long[] d3 = dijkstra(reverse, dest);

        long ans = Long.MAX_VALUE;

        // Find the best meeting node
        for (int i = 0; i < n; i++) {

            if (d1[i] == Long.MAX_VALUE ||
                d2[i] == Long.MAX_VALUE ||
                d3[i] == Long.MAX_VALUE) {
                continue;
            }

            long total = d1[i] + d2[i] + d3[i];

            ans = Math.min(ans, total);
        }

        return ans == Long.MAX_VALUE ? -1 : ans;
    }

    // Dijkstra algorithm
    private long[] dijkstra(List<int[]>[] graph, int src) {

        int n = graph.length;

        long[] dist = new long[n];

        Arrays.fill(dist, Long.MAX_VALUE);

        PriorityQueue<long[]> pq =
            new PriorityQueue<>((a, b) ->
                Long.compare(a[0], b[0]));

        dist[src] = 0;

        pq.add(new long[]{0, src});

        while (!pq.isEmpty()) {

            long[] curr = pq.poll();

            long d = curr[0];
            int node = (int) curr[1];

            if (d > dist[node]) continue;

            for (int[] edge : graph[node]) {

                int next = edge[0];
                int weight = edge[1];

                long newDist = d + weight;

                if (newDist < dist[next]) {

                    dist[next] = newDist;

                    pq.add(new long[]{newDist, next});
                }
            }
        }

        return dist;
    }
}