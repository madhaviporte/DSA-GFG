
import java.util.*;

class Solution {

    int reachableRooms(int n, int gates[][]) {

        ArrayList<Integer>[] adj = new ArrayList[n + 1];
        ArrayList<Integer>[] rev = new ArrayList[n + 1];

        for (int i = 0; i <= n; i++) {
            adj[i] = new ArrayList<>();
            rev[i] = new ArrayList<>();
        }

        for (int[] edge : gates) {
            int u = edge[0];
            int v = edge[1];

            adj[u].add(v);
            rev[v].add(u);
        }

        boolean[] visited = new boolean[n + 1];
        Stack<Integer> st = new Stack<>();

        // First DFS
        for (int i = 1; i <= n; i++) {
            if (!visited[i]) {
                dfs1(i, adj, visited, st);
            }
        }

        Arrays.fill(visited, false);

        int[] comp = new int[n + 1];
        int count = 0;

        // Second DFS to find SCCs
        while (!st.isEmpty()) {
            int node = st.pop();

            if (!visited[node]) {
                count++;
                dfs2(node, rev, visited, comp, count);
            }
        }

        // Find sink SCCs
        boolean[] outgoing = new boolean[count + 1];

        for (int[] edge : gates) {
            int u = edge[0];
            int v = edge[1];

            if (comp[u] != comp[v]) {
                outgoing[comp[u]] = true;
            }
        }

        int sinkCount = 0;
        int sink = -1;

        for (int i = 1; i <= count; i++) {
            if (!outgoing[i]) {
                sinkCount++;
                sink = i;
            }
        }

        if (sinkCount != 1) {
            return 0;
        }

        int ans = 0;

        for (int i = 1; i <= n; i++) {
            if (comp[i] == sink) {
                ans++;
            }
        }

        return ans;
    }

    void dfs1(int node, ArrayList<Integer>[] adj,
              boolean[] visited, Stack<Integer> st) {

        visited[node] = true;

        for (int next : adj[node]) {
            if (!visited[next]) {
                dfs1(next, adj, visited, st);
            }
        }

        st.push(node);
    }

    void dfs2(int node, ArrayList<Integer>[] rev,
              boolean[] visited, int[] comp, int id) {

        visited[node] = true;
        comp[node] = id;

        for (int next : rev[node]) {
            if (!visited[next]) {
                dfs2(next, rev, visited, comp, id);
            }
        }
    }
}
