class Solution {

    int[] parent;
    int[] size;

    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public void union(int a, int b) {

        int pa = find(a);
        int pb = find(b);

        if (pa == pb) return;

        if (size[pa] < size[pb]) {
            parent[pa] = pb;
            size[pb] += size[pa];
        } else {
            parent[pb] = pa;
            size[pa] += size[pb];
        }
    }

    public int largestComponentSize(int[] nums) {

        int max = 0;

        for (int num : nums) {
            max = Math.max(max, num);
        }

        parent = new int[max + 1];
        size = new int[max + 1];

        for (int i = 0; i <= max; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        int[] owner = new int[max + 1];

        for (int num : nums) {

            int x = num;

            for (int factor = 2; factor <= x / factor; factor++) {

                if (x % factor == 0) {

                    if (owner[factor] != 0) {
                        union(num, owner[factor]);
                    } else {
                        owner[factor] = num;
                    }

                    while (x % factor == 0) {
                        x /= factor;
                    }
                }
            }

            // Handle remaining prime factor
            if (x > 1) {

                if (owner[x] != 0) {
                    union(num, owner[x]);
                } else {
                    owner[x] = num;
                }
            }
        }

        int ans = 0;

        for (int num : nums) {
            ans = Math.max(ans, size[find(num)]);
        }

        return ans;
    }
}