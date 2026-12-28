class Solution {

    public boolean isPossible(int n, List<List<Integer>> edges) {

        int[] degree = new int[n + 1];

        Set<Long> set = new HashSet<>();

        for (List<Integer> edge : edges) {

            int u = edge.get(0);
            int v = edge.get(1);

            degree[u]++;
            degree[v]++;

            set.add((long) u * 100001 + v);
            set.add((long) v * 100001 + u);
        }

        List<Integer> odd = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            if (degree[i] % 2 != 0) {
                odd.add(i);
            }
        }

        int count = odd.size();

        if (count == 0) {
            return true;
        }

        if (count == 2) {

            int a = odd.get(0);
            int b = odd.get(1);

            // Option 1: Connect a and b directly
            if (!set.contains((long) a * 100001 + b)) {
                return true;
            }

            // Option 2: Connect both to another node
            for (int i = 1; i <= n; i++) {

                if (i == a || i == b) {
                    continue;
                }

                if (!set.contains((long) a * 100001 + i) &&
                    !set.contains((long) b * 100001 + i)) {
                    return true;
                }
            }

            return false;
        }

        if (count == 4) {

            int a = odd.get(0);
            int b = odd.get(1);
            int c = odd.get(2);
            int d = odd.get(3);

            if (!set.contains((long) a * 100001 + b) &&
                !set.contains((long) c * 100001 + d)) {
                return true;
            }

            if (!set.contains((long) a * 100001 + c) &&
                !set.contains((long) b * 100001 + d)) {
                return true;
            }

            if (!set.contains((long) a * 100001 + d) &&
                !set.contains((long) b * 100001 + c)) {
                return true;
            }
        }

        return false;
    }
}