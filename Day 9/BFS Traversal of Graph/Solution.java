class Solution {
    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        ArrayList<Integer> ans = new ArrayList<>();
        int v = adj.size();
        boolean[] visited = new boolean[v];
        Queue<Integer> queue = new ArrayDeque<>();
        int startNode = 0;

        visited[startNode] = true;
        queue.offer(startNode);
        while (!queue.isEmpty()) {
            int current = queue.poll();
            ans.add(current);
            for (int neighbor : adj.get(current)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(neighbor);
                }
            }
        }
        return ans;
    }
}
