class Solution {
    public int orangesRotting(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        Queue<int[]> q = new LinkedList<>();
        int fresh = 0;
        int time = 0;

        // add rottan oranges in the queue & increace the count of fresh oranges
        for (int i = 0; i < m; i++){
            for (int j = 0; j < n; j++){
                if(grid[i][j] == 2) q.add(new int[] {i,j});
                if(grid[i][j] == 1) fresh++;
            }
        }

        // make 4 directions --> up, down, left, right 
        // Starting index is (0,0) 
        int[][] direction = {{-1,0}, {1,0}, {0,-1}, {0,1}};

        // process multiple source BFS level by level & then increase the time
        while(!q.isEmpty() && fresh > 0){

            int size = q.size();

            for (int i = 0; i < size; i++){

                // process level by level
                int[] curr = q.poll();
                int row = curr[0];
                int col = curr[1];

                for (int[] dir : direction){

                    int nr = row + dir[0];
                    int nc = col + dir[1];

                    if(nr >= 0 && nr < m && nc >= 0 && nc < n && grid[nr][nc] == 1){
                        grid[nr][nc] = 2; // make this rottan
                        fresh--;  // decrease the fresh oranges count
                        q.add(new int[] {nr, nc});  // add in the queue
                    }

                }
            }

            // after processing level then increase time
            time++;
        }

        return fresh == 0 ? time : -1;
        
    }
}