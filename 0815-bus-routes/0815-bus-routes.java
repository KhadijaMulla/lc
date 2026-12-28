class Solution {
    public int numBusesToDestination(
        int[][] routes, int source, int target) {

        if (source == target) return 0;

        Map<Integer, List<Integer>> map = new HashMap<>();

        // Store stop -> bus routes
        for (int i = 0; i < routes.length; i++) {

            for (int stop : routes[i]) {

                map.putIfAbsent(stop, new ArrayList<>());

                map.get(stop).add(i);
            }
        }

        Queue<Integer> q = new LinkedList<>();

        Set<Integer> visitedStops = new HashSet<>();
        boolean[] visitedRoutes = new boolean[routes.length];

        q.add(source);
        visitedStops.add(source);

        int buses = 0;

        while (!q.isEmpty()) {

            int size = q.size();
            buses++;

            for (int i = 0; i < size; i++) {

                int stop = q.poll();

                for (int route : map.getOrDefault(
                    stop, new ArrayList<>())) {

                    if (visitedRoutes[route]) continue;

                    visitedRoutes[route] = true;

                    for (int nextStop : routes[route]) {

                        if (nextStop == target) {
                            return buses;
                        }

                        if (!visitedStops.contains(nextStop)) {

                            visitedStops.add(nextStop);
                            q.add(nextStop);
                        }
                    }
                }
            }
        }

        return -1;
    }
}