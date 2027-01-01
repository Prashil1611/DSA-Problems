class Solution {
    public int removeElement(int[] nums, int val) {

        int n = nums.length;
        int count = 0;

        for (int num : nums){
            if(num == val) count++;
        }

        int k = n - count;

        int i = 0;
        int j = n-1;

        while(i <= j){

            if(nums[i] == val && nums[j] != val){
                int tmp = nums[i];
                nums[i] = nums[j];
                nums[j] = tmp;
                i++; j--;
            }
            else if(nums[i] != val){
                i++;
            }
            if(nums[j] == val){
                j--;
            }

        }

        return k;
        
    }
}