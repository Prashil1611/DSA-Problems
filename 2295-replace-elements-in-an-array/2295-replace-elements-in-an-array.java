class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        int n = nums.length;
        // int[] arr = new int[n];/

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++){
            map.put(nums[i], i);
        }

        for (int i = 0; i < operations.length; i++){
            
            int old = operations[i][0];
            int New = operations[i][1];

            int index = map.get(old);
            nums[index] = New;

            map.remove(old);
            map.put(New, index);

        }

        return nums;

    }

    // private void helper(int[] arr, int old, int New){

    //     for (int i = 0; i < arr.length; i++){
    //         if(arr[i] == old){
    //             arr[i] = New;
    //         }
    //     }

    // }
}