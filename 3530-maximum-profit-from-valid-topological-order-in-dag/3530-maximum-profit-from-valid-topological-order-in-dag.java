
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        // Step 1: Store prerequisites using bitmask
        int[] need = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            need[v] |= (1 << u);
        }

        // Step 2: DP array
        int total = 1 << n;

        int[] dp = new int[total];

        Arrays.fill(dp, -1);

        dp[0] = 0;

        // Step 3: Traverse all masks
        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            // Current position
            int pos = Integer.bitCount(mask) + 1;

            // Step 4: Try every unprocessed node
            for (int i = 0; i < n; i++) {

                // Already processed
                if ((mask & (1 << i)) != 0) {
                    continue;
                }

                // Check prerequisites
                if ((mask & need[i]) == need[i]) {

                    int newMask = mask | (1 << i);

                    int profit = dp[mask] + score[i] * pos;

                    dp[newMask] = Math.max(
                        dp[newMask], profit
                    );
                }
            }
        }

        return dp[total - 1];
    }
}
