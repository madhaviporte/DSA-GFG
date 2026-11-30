class Solution {
    static final int MOD = 1000000007;

    public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {

        int n = adj.size();

        int[] indegree = new int[n];

        // Calculate indegree
        for (int i = 0; i < n; i++) {
            for (int next : adj.get(i)) {
                indegree[next]++;
            }
        }

        // Topological sort
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }

        // dp[i] = number of paths from u to i
        long[] dp = new long[n];
        dp[u] = 1;

        while (!q.isEmpty()) {

            int node = q.poll();

            for (int next : adj.get(node)) {

                dp[next] = (dp[next] + dp[node]) % MOD;

                indegree[next]--;

                if (indegree[next] == 0) {
                    q.add(next);
                }
            }
        }

        return (int) dp[v];
    }
}