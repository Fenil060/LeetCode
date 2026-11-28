
import java.util.*;

class Solution {
    public long[] earliestActivationTimes(int n, int[][] edges, int[] requiredSignals) {

        List<int[]>[] adj = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int delay = edge[2];

            adj[u].add(new int[] { v, delay });
        }

        long[] ans = new long[n];
        Arrays.fill(ans, -1);

        int[] count = new int[n];

        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[1], b[1]));
        
        ans[0] = 0;
        
        for (int[] edge : adj[0]) {
            pq.offer(new long[] { edge[0], edge[1] });
        }

        while (!pq.isEmpty()) {

            long[] curr = pq.poll();

            int node = (int) curr[0];
            long time = curr[1];

            if (ans[node] != -1) {
                continue;
            }

            count[node]++;

            if (count[node] == requiredSignals[node]) {

                ans[node] = time;

                for (int[] edge : adj[node]) {

                    int next = edge[0];
                    int delay = edge[1];

                    pq.offer(new long[] { next, time + delay });
                }
            }
        }

        return ans;
    }
}
