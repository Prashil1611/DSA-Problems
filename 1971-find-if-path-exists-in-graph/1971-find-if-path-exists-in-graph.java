class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < edges.length; i++){

            int u = edges[i][0];
            int v = edges[i][1];

            adj.get(u).add(v);
            adj.get(v).add(u);

        }

        // // using DFS
        // return helper(adj, source, destination, new boolean[n]);

        // Using BFS
        Queue<Integer> q = new LinkedList<>();
        q.add(source);

        boolean[] visited = new boolean[n];
        visited[source] = true;

        while(!q.isEmpty()){

            int node = q.poll();

            if(node == destination) return true;

            for (int neighbour : adj.get(node)){

                if(!visited[neighbour]){
                    visited[neighbour] = true;
                    q.add(neighbour);
                }
            }
        }

        return false;

    }

    // // using DFS
    // private boolean helper(List<List<Integer>> adj, int src, int dest, boolean[] visited){

    //     if(src == dest) return true;

    //     visited[src] = true;

    //     for (int neighbour : adj.get(src)){

    //         if(!visited[neighbour] && helper(adj, neighbour, dest, visited)){
    //             return true;
    //         }

    //     }

    //     return false;
    // }
}