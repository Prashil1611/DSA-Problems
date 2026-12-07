/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {

    // class Result{
    //     List<List<Integer>> ans = new ArrayList<>();
    // }

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        
        // Result res = new Result();
        List<Integer> partial_ans = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();

        helper(root, targetSum, partial_ans, ans);

        return ans;

    }

    private void helper(TreeNode root, int target, List<Integer> partial_ans, List<List<Integer>> ans){

        if(root == null) return;

        partial_ans.add(root.val);

        if(root.left == null && root.right == null){
            if(target == root.val){
                ans.add(new ArrayList<>(partial_ans));
            }
        }

        else{
            helper(root.left, target - root.val, partial_ans, ans);
            helper(root.right, target - root.val, partial_ans, ans);
        }

        partial_ans.remove(partial_ans.size() - 1);
        
    }
}