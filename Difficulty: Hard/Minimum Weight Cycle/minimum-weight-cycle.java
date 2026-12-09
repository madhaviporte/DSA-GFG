class Solution {
    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        // code here
        int V = adj.size();
                int ans = Integer.MAX_VALUE;
                int INF = Integer.MAX_VALUE;

                // Traverse every undirected edge once
                for (int u = 0; u < V; u++) {
                    for (ArrayList<Integer> edge : adj.get(u)) {
                        int v = edge.get(0);
                        int w = edge.get(1);

                        if (u >= v) continue;

                        int[] dist = new int[V];
                        Arrays.fill(dist, INF);

                        PriorityQueue<int[]> pq = new PriorityQueue<>(
                            (a, b) -> Integer.compare(a[0], b[0])
                        );

                        dist[u] = 0;
                        pq.offer(new int[]{0, u});

                        // Run Dijkstra after excluding current edge
                        while (!pq.isEmpty()) {
                            int[] curr = pq.poll();

                            int d = curr[0];
                            int node = curr[1];

                            if (d != dist[node]) continue;

                            for (ArrayList<Integer> e : adj.get(node)) {
                                int next = e.get(0);
                                int wt = e.get(1);

                                // Skip the selected edge
                                if ((node == u && next == v) ||
                                    (node == v && next == u)) {
                                    continue;
                                }

                                if (d + wt < dist[next]) {
                                    dist[next] = d + wt;
                                    pq.offer(new int[]{dist[next], next});
                                }
                            }
                        }

                        if (dist[v] != INF) {
                            ans = Math.min(ans, dist[v] + w);
                        }
                    }
                }

                return ans;
    }
}