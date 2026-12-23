class Solution {

    List<int[]> list = new ArrayList<>();

    public List<List<Integer>> verticalTraversal(TreeNode root) {
        dfs(root, 0, 0);

        Collections.sort(list, (a, b) -> {
            if (a[1] != b[1]) {
                return a[1] - b[1];      // column
            }
            if (a[0] != b[0]) {
                return a[0] - b[0];      // row
            }
            return a[2] - b[2];          // value
        });

        List<List<Integer>> ans = new ArrayList<>();

        int prevCol = Integer.MIN_VALUE;

        for (int[] node : list) {
            int row = node[0];
            int col = node[1];
            int val = node[2];

            if (col != prevCol) {
                ans.add(new ArrayList<>());
                prevCol = col;
            }

            ans.get(ans.size() - 1).add(val);
        }

        return ans;
    }

    public void dfs(TreeNode root, int row, int col) {
        if (root == null) {
            return;
        }

        list.add(new int[]{row, col, root.val});

        dfs(root.left, row + 1, col - 1);
        dfs(root.right, row + 1, col + 1);
    }
}