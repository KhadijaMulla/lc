class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
      List<List<Integer>>results=new ArrayList<>();
      if(root==null){
        return results;
      }
      Queue<TreeNode>q=new LinkedList<>();
      q.offer(root);
      while(!q.isEmpty()){
        int size=q.size();
        List<Integer>level=new ArrayList<>();
        for(int i=0;i<size;i++){
            
            TreeNode node=q.poll();
            level.add(node.val);

            if(node.left!=null){
                q.offer(node.left);
            }
            if(node.right!=null){
                q.offer(node.right);
            }
        }
        results.add(level);
      }
      return results;
    }
}




