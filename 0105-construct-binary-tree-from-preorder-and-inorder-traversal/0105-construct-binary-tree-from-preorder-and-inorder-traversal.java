import java.util.*;

class Solution {

    int preIndex = 0;
    HashMap<Integer, Integer> map = new HashMap<>();

    public TreeNode buildTree(int[] preorder, int[] inorder) {

        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }

        return build(preorder, 0, inorder.length - 1);
    }

    public TreeNode build(int[] preorder, int start, int end) {

        if (start > end)
            return null;

        TreeNode root = new TreeNode(preorder[preIndex++]);

        int index = map.get(root.val);

        root.left = build(preorder, start, index - 1);
        root.right = build(preorder, index + 1, end);

        return root;
    }
}

