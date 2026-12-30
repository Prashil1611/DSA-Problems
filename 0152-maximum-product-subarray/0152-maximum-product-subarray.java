class Solution {
    public int maxProduct(int[] nums) {

        int n = nums.length;

        int[] maxDp = new int[n];
        int[] minDp = new int[n];

        maxDp[0] = nums[0];
        minDp[0] = nums[0];

        for (int i = 1; i < n; i++){

            int product1 = maxDp[i-1] * nums[i];
            int product2 = minDp[i-1] * nums[i];

            maxDp[i] = Math.max(nums[i], Math.max(product1, product2));
            minDp[i] = Math.min(nums[i], Math.min(product1, product2));

        }

        int max = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++){
            max = Math.max(max, maxDp[i]);
        }

        return max;
        
    }
}