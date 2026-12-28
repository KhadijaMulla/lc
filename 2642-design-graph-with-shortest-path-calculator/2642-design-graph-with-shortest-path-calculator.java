
class Graph {

    List<int[]>[] graph;

    public Graph(int n, int[][] edges) {

        graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {
            graph[edge[0]].add(new int[]{edge[1], edge[2]});
        }
    }

    public void addEdge(int[] edge) {

        graph[edge[0]].add(new int[]{edge[1], edge[2]});
    }

    public int shortestPath(int node1, int node2) {

        int n = graph.length;

        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);

        PriorityQueue<int[]> pq =
            new PriorityQueue<>((a, b) -> a[1] - b[1]);

        dist[node1] = 0;
        pq.offer(new int[]{node1, 0});

        while (!pq.isEmpty()) {

            int[] curr = pq.poll();

            int node = curr[0];
            int distance = curr[1];

            if (distance > dist[node]) {
                continue;
            }

            if (node == node2) {
                return distance;
            }

            for (int[] next : graph[node]) {

                int neighbor = next[0];
                int weight = next[1];

                int newDist = distance + weight;

                if (newDist < dist[neighbor]) {

                    dist[neighbor] = newDist;

                    pq.offer(new int[]{neighbor, newDist});
                }
            }
        }

        return -1;
    }
}
