class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {

        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++){
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < times.length; i++){
            int u = times[i][0];
            int v = times[i][1];
            int w = times[i][2];
            adj.get(u).add(new int[]{v, w});
        }

        int[] dist = new int[n+1];
        for (int i = 1; i <= n; i++){
            dist[i] = Integer.MAX_VALUE;
        }
        dist[k] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0]));
        
        pq.add(new int[]{0, k});

        while(!pq.isEmpty()){

            int[] tmp = pq.poll();
            int distance = tmp[0];
            int node = tmp[1];

            if(distance > dist[node]) continue;

            for (int[] neighbour : adj.get(node)){

                int nextNode = neighbour[0];
                int weight = neighbour[1];

                int newDist = distance + weight;

                if(newDist < dist[nextNode]){
                    dist[nextNode] = newDist;
                    pq.add(new int[]{newDist, nextNode});
                }
            }
        }

        int ans = 0;
        for (int i = 1; i <= n; i++){
            if(dist[i] == Integer.MAX_VALUE) return -1;
            ans = Math.max(ans, dist[i]);
        }

        return ans;
        
    }
}