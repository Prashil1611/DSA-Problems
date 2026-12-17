class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {

        // this is same as it topological sort

        // 1st create a adj list for given prerequisites
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++){
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < numCourses; i++){

            for (int[] edge : prerequisites){

                int u = edge[0];
                int v = edge[1];
                adj.get(v).add(u);

            }
        }

        int n = numCourses;
        // boolean[] visited = new boolean[n];
        // boolean[] pathVisited = new boolean[n];

        // // if using DFS we need a stack
        // Stack<Integer> st = new Stack<>();
        
        // for (int i = 0; i < n; i++){

        //     if(!visited[i]){
        //         if(dfs(adj, i, st, visited, pathVisited)){
        //             return new int[0];
        //         }
        //     }

        // }

        // int[] ans = new int[n];
        // for (int i = 0; i < n; i++){
        //     ans[i] = st.pop();
        // }

        // return ans;

        // Using BFS Kahn's algorithm we need indegree[]
        int[] indegree = new int[n];
        for (int i = 0; i < n; i++){
            for (int v : adj.get(i)){
                indegree[v]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < n; i++){
            if(indegree[i] == 0) q.add(i);
        }

        int i = 0;
        int[] ans = new int[n];

        while(!q.isEmpty()){

            int node = q.poll();
            ans[i++] = node;

            for (int neighbour : adj.get(node)){

                indegree[neighbour]--;
                
                if(indegree[neighbour] == 0){
                    q.add(neighbour);
                }
            }
        }

        if(i != n) return new int[0];

        return ans;

    }

    // // Using DFS
    // private boolean dfs(List<List<Integer>> adj, int src, Stack<Integer> st, boolean[] visited, boolean[] pathVisited){

    //     visited[src] = true;
    //     pathVisited[src] = true;

    //     for (int neighbour : adj.get(src)){

    //         if(!visited[neighbour]){
    //             if(dfs(adj, neighbour, st, visited, pathVisited)){
    //                 return true;
    //             }
    //         }
    //         else if(pathVisited[neighbour]) {
    //             return true;
    //         }
    //     }
        
    //     pathVisited[src] = false;
    //     st.push(src);

    //     return false;

    // }

}