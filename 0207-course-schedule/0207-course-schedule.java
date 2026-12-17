class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        
        // this is same as it is detect cycle in directed graph
        // but if cycle exits --> return false otherwise return true

        int n = numCourses;
        
        // create a adj list
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }

        for (int[] edge : prerequisites){
            int u = edge[0];
            int v = edge[1];
            adj.get(v).add(u);
        }

        // // Using DFS
        // boolean[] visited = new boolean[n];
        // boolean[] pathVisited = new boolean[n];

        // for (int i = 0; i < n; i++){

        //     if(!visited[i]){

        //         if(dfs(adj, i, visited, pathVisited)){
        //             return false;
        //         }

        //     }
        // }

        // return true;


        // Using BFS --> Kanh's Algorithm
        int[] indegree = new int[n];
        for (int i = 0; i < n; i++){
            for (int v : adj.get(i)){
                indegree[v]++;
            }
        }

        // which vertex or node indegree is 0 then add in queue
        Queue<Integer> q =  new LinkedList<>();
        for (int i = 0; i < n; i++){
            if(indegree[i] == 0) q.add(i);
        }

        int count = 0;

        while(!q.isEmpty()){

            int node = q.poll();
            count++;

            for (int neighbour : adj.get(node)){
                indegree[neighbour]--;
                if(indegree[neighbour] == 0){
                    q.add(neighbour);
                }
            }
        }

        return count == n;

    }

    // // Using DFS
    // private boolean dfs(List<List<Integer>> adj, int src, boolean[] visited, boolean[] pathVisited){

    //     visited[src] = true;
    //     pathVisited[src] = true;

    //     for (int neighbour : adj.get(src)){

    //         if(!visited[neighbour]){

    //             if(dfs(adj, neighbour, visited, pathVisited)){
    //                 return true;
    //             }
    //         }
    //         else if(pathVisited[neighbour]){
    //             return true;
    //         }

    //     }

    //     pathVisited[src] = false;

    //     return false;
    // }
}