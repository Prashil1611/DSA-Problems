class Solution {
    public boolean stoneGame(int[] piles) {

        // return true;

        return helper(0, piles.length-1, piles, new Integer[piles.length][piles.length]) >= 0;
        
    }

    private int helper(int start, int end, int[] piles, Integer[][] dp){

        if(start == end) return piles[start];

        if(dp[start][end] != null) return dp[start][end];

        int takeStart = piles[start] - helper(start+1, end, piles, dp);
        int takeEnd = piles[end] - helper(start, end-1, piles, dp);

        return dp[start][end] = Math.max(takeStart, takeEnd);
    }
}