class Solution {
    int[] parent;

    int find(int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]);
        return parent[x];
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];

        for (int i = 0; i < n; i++)
            parent[i] = i;

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int ru = find(u);
            int rv = find(v);

            if (ru == rv) {
                result[i] = true;
                continue;
            }

            boolean allowed = true;

            for (int[] r : restrictions) {
                int a = find(r[0]);
                int b = find(r[1]);

                if ((a == ru && b == rv) || (a == rv && b == ru)) {
                    allowed = false;
                    break;
                }
            }

            if (allowed) {
                parent[ru] = rv;
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }
}