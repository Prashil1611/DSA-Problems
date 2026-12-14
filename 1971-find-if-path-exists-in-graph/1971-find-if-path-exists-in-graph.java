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

        return helper(adj, source, destination, new boolean[n]);

    }

    private boolean helper(List<List<Integer>> adj, int src, int dest, boolean[] visited){
        
        if(src == dest) return true;
        
        visited[src] = true;
        
        for (int i = 0; i < adj.get(src).size(); i++){
            
            int neighbour = adj.get(src).get(i);
            if(!visited[neighbour] && helper(adj, neighbour, dest, visited)){
                return true;
            }
            
        }
        
        return false;
    }
}