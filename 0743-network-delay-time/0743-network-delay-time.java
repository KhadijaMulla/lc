import java.util.*;

class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {

        // Build adjacency list
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] time : times) {
            int u = time[0];
            int v = time[1];
            int wt = time[2];

            adj.get(u).add(new int[]{v, wt});
        }

        // Distance array
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);

        dist[k] = 0;

        // Visited nodes
        HashSet<Integer> set = new HashSet<>();

        for (int i = 1; i <= n; i++) {

            // Find minimum distance unvisited node
            int node = -1;
            int min = Integer.MAX_VALUE;

            for (int j = 1; j <= n; j++) {
                if (!set.contains(j) && dist[j] < min) {
                    min = dist[j];
                    node = j;
                }
            }

            // No reachable node
            if (node == -1) {
                break;
            }

            // Mark visited
            set.add(node);

            // Relax neighbours
            for (int[] edge : adj.get(node)) {

                int neighbour = edge[0];
                int weight = edge[1];

                if (dist[node] + weight < dist[neighbour]) {
                    dist[neighbour] = dist[node] + weight;
                }
            }
        }

        // Find maximum shortest distance
        int answer = 0;

        for (int i = 1; i <= n; i++) {

            if (dist[i] == Integer.MAX_VALUE) {
                return -1;
            }

            answer = Math.max(answer, dist[i]);
        }

        return answer;
    }
}