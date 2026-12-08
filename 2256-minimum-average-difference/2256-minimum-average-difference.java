class Solution {
    public int minimumAverageDifference(int[] nums) {

        long rightSum = 0;
        int n = nums.length;

        for (int num : nums){
            rightSum += num;
        }

        long preSum = 0;
        long ans = Long.MAX_VALUE;
        int index = 0;

        for (int i = 0; i < n; i++){

            preSum += nums[i];
            rightSum -= nums[i];

            long leftAvg = preSum / (i+1);
            long rightAvg = 0;

            if(i != n-1){
                rightAvg = rightSum / (n-i-1);
            }

            long tmpAns = Math.abs(rightAvg -  leftAvg);
            
            if(tmpAns < ans){
                ans = tmpAns;
                index = i;
            }

            System.out.print(tmpAns);

        }

        return index;

    }
}