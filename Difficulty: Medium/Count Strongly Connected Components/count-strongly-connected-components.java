class Solution {

    void dfs1(int node, ArrayList<ArrayList<Integer>> adj,
              boolean[] vis, Stack<Integer> st) {
        vis[node] = true;

        for (int v : adj.get(node)) {
            if (!vis[v]) {
                dfs1(v, adj, vis, st);
            }
        }

        st.push(node);
    }

    void dfs2(int node, ArrayList<ArrayList<Integer>> adj,
              boolean[] vis) {
        vis[node] = true;

        for (int v : adj.get(node)) {
            if (!vis[v]) {
                dfs2(v, adj, vis);
            }
        }
    }

    public int countSCC(ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        boolean[] vis = new boolean[V];
        Stack<Integer> st = new Stack<>();

        // First DFS
        for (int i = 0; i < V; i++) {
            if (!vis[i]) {
                dfs1(i, adj, vis, st);
            }
        }

        // Transpose graph
        ArrayList<ArrayList<Integer>> transpose = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            transpose.add(new ArrayList<>());
        }

        for (int i = 0; i < V; i++) {
            for (int v : adj.get(i)) {
                transpose.get(v).add(i);
            }
        }

        // Reset visited array
        Arrays.fill(vis, false);

        int count = 0;

        // Second DFS
        while (!st.isEmpty()) {
            int node = st.pop();

            if (!vis[node]) {
                dfs2(node, transpose, vis);
                count++;
            }
        }

        return count;
    }
}