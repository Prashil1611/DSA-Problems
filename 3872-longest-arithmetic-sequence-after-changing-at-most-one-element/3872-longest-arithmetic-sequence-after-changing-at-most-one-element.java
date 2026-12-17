
class Solution {
    public int longestArithmetic(int[] nums) {

        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        Arrays.fill(left, 2);
        Arrays.fill(right, 2);

        left[0] = 1;
        right[n - 1] = 1;

        // Step 1: Calculate left array
        for (int i = 2; i < n; i++) {

            if (nums[i] - nums[i - 1] ==
                nums[i - 1] - nums[i - 2]) {

                left[i] = left[i - 1] + 1;
            }
        }

        // Step 2: Calculate right array
        for (int i = n - 3; i >= 0; i--) {

            if (nums[i + 1] - nums[i] ==
                nums[i + 2] - nums[i + 1]) {

                right[i] = right[i + 1] + 1;
            }
        }

        // Step 3: Replace first or last element
        int ans = Math.max(left[n - 2], right[1]) + 1;

        // Step 4: Try replacing every middle element
        for (int i = 1; i < n - 1; i++) {

            int diff = nums[i + 1] - nums[i - 1];

            // We can connect both sides only if
            // the difference can be divided by 2
            if (diff % 2 == 0) {

                diff = diff / 2;

                int count = 3;

                // Extend left side
                if (i > 1 &&
                    nums[i - 1] - nums[i - 2] == diff) {

                    count += left[i - 1] - 1;
                }

                // Extend right side
                if (i < n - 2 &&
                    nums[i + 2] - nums[i + 1] == diff) {

                    count += right[i + 1] - 1;
                }

                ans = Math.max(ans, count);
            }

            // Extend only left or right side
            ans = Math.max(ans, left[i - 1] + 1);
            ans = Math.max(ans, right[i + 1] + 1);
        }

        return ans;
    }
}
