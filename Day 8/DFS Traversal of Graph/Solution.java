class Solution {
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        boolean[] visited = new boolean[n];
        ArrayList<Integer> ans = new ArrayList<>();
        traversal(adj, visited, 0, ans);
        return ans;
        // code here
    }

    public static void traversal(ArrayList<ArrayList<Integer>> adj, boolean[] visited, int node, ArrayList<Integer> ans) {
        visited[node] = true;
        ans.add(node);
        for (int it : adj.get(node)) {
            if (!visited[it]) {
                traversal(adj, visited, it, ans);
            }
        }
    }
}
