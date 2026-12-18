class Solution {
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        // Code here
        int V= adj.size();
        boolean[] visited=new boolean[V];
        for(int i=0;i<V;i++){
            if(!visited[i]){
                if(dfs(adj,i,visited,-1)){
                    return true;
                }
            }
            
        }
        return false;
        
        
    }
    public boolean dfs(ArrayList<ArrayList<Integer>> adj,int node,boolean[] visited,int parent){
        visited[node]=true;
        for(int it:adj.get(node)){
            if(visited[it]!=true){
                if(dfs(adj,it,visited,node)){
                    return true;
                }
                
            }else if(it!=parent){
                return true;
            }
            
        }
        return false;
    }
}