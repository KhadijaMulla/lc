
class Solution {

    class Pair {
        TreeNode node;
        int index;

        Pair(TreeNode node, int index) {
            this.node = node;
            this.index = index;
        }
    }

    public int widthOfBinaryTree(TreeNode root) {

        if (root == null) {
            return 0;
        }

        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(root, 0));

        int ans = 0;

        while (!q.isEmpty()) {

            int size = q.size();
            int min = q.peek().index;
            int first = 0;
            int last = 0;

            for (int i = 0; i < size; i++) {

                Pair p = q.poll();

                int curr = p.index - min;

                if (i == 0) {
                    first = curr;
                }

                if (i == size - 1) {
                    last = curr;
                }

                if (p.node.left != null) {
                    q.offer(new Pair(p.node.left, 2 * curr + 1));
                }

                if (p.node.right != null) {
                    q.offer(new Pair(p.node.right, 2 * curr + 2));
                }
            }

            ans = Math.max(ans, last - first + 1);
        }

        return ans;
    }
}
