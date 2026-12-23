class Solution {
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        ArrayList<Integer> ans = new ArrayList<>();
        
        HashMap<TreeNode, TreeNode> parent = new HashMap<>();
        Queue<TreeNode> queue = new LinkedList<>();
        
        queue.offer(root);
        
        // Store parent of every node
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            
            if (node.left != null) {
                parent.put(node.left, node);
                queue.offer(node.left);
            }
            
            if (node.right != null) {
                parent.put(node.right, node);
                queue.offer(node.right);
            }
        }
        
        // BFS starting from target
        queue.offer(target);
        HashSet<TreeNode> visited = new HashSet<>();
        visited.add(target);
        
        int distance = 0;
        
        while (!queue.isEmpty()) {
            int size = queue.size();
            
            if (distance == k) {
                while (!queue.isEmpty()) {
                    ans.add(queue.poll().val);
                }
                return ans;
            }
            
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                
                if (node.left != null && !visited.contains(node.left)) {
                    visited.add(node.left);
                    queue.offer(node.left);
                }
                
                if (node.right != null && !visited.contains(node.right)) {
                    visited.add(node.right);
                    queue.offer(node.right);
                }
                
                if (parent.containsKey(node) && !visited.contains(parent.get(node))) {
                    visited.add(parent.get(node));
                    queue.offer(parent.get(node));
                }
            }
            
            distance++;
        }
        
        return ans;
    }
}