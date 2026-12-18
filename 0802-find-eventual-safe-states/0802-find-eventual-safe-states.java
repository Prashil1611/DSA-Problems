class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {

        int n = graph.length;

        boolean[] visited = new boolean[n];
        boolean[] pathVisited = new boolean[n];
        boolean[] safe = new boolean[n];

        for (int i = 0; i < n; i++){

            if(!visited[i]){
                dfs(graph, i, visited, pathVisited, safe);
            }

        }

        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; i++){
            if(safe[i]) ans.add(i);
        }

        return ans;
        
    }

    private boolean dfs(int[][] graph, int src, boolean[] visited, boolean[] pathVisited, boolean[] safe){

        visited[src] = true;
        pathVisited[src] = true;

        for (int neighbour : graph[src]){

            if(!visited[neighbour]){

                if(dfs(graph, neighbour, visited, pathVisited, safe)){
                    return true;
                }
            }
            else if(pathVisited[neighbour]){
                return true;
            }
        }

        pathVisited[src] = false;
        safe[src] = true;

        return false;

    }
}