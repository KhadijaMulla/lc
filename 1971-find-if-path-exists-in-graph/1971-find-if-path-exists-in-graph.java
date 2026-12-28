class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {

        ArrayList<ArrayList<Integer>>adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int []edge:edges){
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
            
        }
        int[]vis=new int[n];
        return dfs(source,destination,adj,vis);
    }

    public boolean dfs(int node, int destination,
                       ArrayList<ArrayList<Integer>> adj,
                       int[] vis) {

                        if(node==destination){
                            return true;
                        }
                        vis[node]=1;

                        for(int neighbor:adj.get(node)){
                            if(vis[neighbor]==0){
                                if(dfs(neighbor,destination,adj,vis)){
                                    return true;
                                }
                            }
                        }
                        return false;
        
    }
}