class Solution {

    public int minimumTotal(List<List<Integer>> triangle) {


        int n = triangle.size();

        // put last row in dp
        int[] dp = new int[n];
        for (int i = 0; i < n; i++){
            dp[i] = triangle.get(n-1).get(i);
        }

        // update or start from 2nd last row
        for (int i = n-2; i >= 0; i--){

            for (int j = 0; j <= i; j++){

                dp[j] = triangle.get(i).get(j) + Math.min(dp[j], dp[j+1]);

            }

        }

        return dp[0];
        
        // int n = triangle.size();

        // int[][] dp = new int[n][n];
        // for (int[] row : dp){
        //     Arrays.fill(row, -1);
        // }

        // return helper(0, 0, triangle, dp);
        
    }

    // private int helper(int i, int j, List<List<Integer>> list, int[][] dp){

    //     // base case
    //     if(i == list.size() - 1){
    //         return list.get(i).get(j);
    //     }

    //     // memorization if ans is already calculated
    //     if(dp[i][j] != -1){
    //         return dp[i][j];
    //     }

    //     int down = helper(i+1, j, list, dp);
    //     int downRight = helper(i+1, j+1, list, dp);

    //     dp[i][j] = list.get(i).get(j) + Math.min(down, downRight);

    //     return dp[i][j];

    // }
}