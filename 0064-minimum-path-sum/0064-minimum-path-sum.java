class Solution {
    public int minPathSum(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m+1][n+1];
        for (int i = 0; i < m; i++){
            for (int j = 0; j < n; j++){
                dp[i][j] = -1;
            }
        }

        return helper(grid, 0, 0, m, n, dp);
        
    }

    private int helper(int[][] grid, int i, int j, int m, int n, int [][] dp){

        if(i == m-1 && j == n-1) return grid[i][j];

        if(dp[i][j] != -1){
            return dp[i][j];
        }

        // go right
        int right = Integer.MAX_VALUE;
        if(j+1 < n){
            right = helper(grid, i, j+1, m, n, dp);
        }

        // go down
        int down = Integer.MAX_VALUE;
        if(i+1 < m){
            down = helper(grid, i+1, j, m, n, dp);
        }

        dp[i][j] = grid[i][j] + Math.min(right, down);

        return dp[i][j];

    }
}