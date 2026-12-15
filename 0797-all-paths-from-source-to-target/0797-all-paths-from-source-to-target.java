class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {

        int n = graph.length;

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> path = new ArrayList<>();

        helper(graph, 0, n-1, ans, path);

        return ans;

    }

    private void helper(int[][] graph, int src, int dest, List<List<Integer>> ans, List<Integer> path){

        // base case 
        if(src == dest){
            path.add(src);
            ans.add(new ArrayList<>(path));
            return;
        }

        // add current node --> src
        path.add(src);

        // visit all its neighbour
        for (int neighbour : graph[src]){
            helper(graph, neighbour, dest, ans, path);
            path.remove(path.size() - 1);
        }

    }
}