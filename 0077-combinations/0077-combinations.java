class Solution {
    public List<List<Integer>> combine(int n, int k) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> partial_ans = new ArrayList<>();

        helper(1, n, k, partial_ans, ans);

        return ans;        
        
    }

    private void helper(int i, int n, int k, List<Integer> partial_ans, List<List<Integer>> ans){

        // base case
        if(i > n){
            if(partial_ans.size() == k){
                ans.add(new ArrayList<>(partial_ans));
            }
            return;
        }

        // choose ith num
        partial_ans.add(i);
        helper(i+1, n, k, partial_ans, ans);
        partial_ans.remove(partial_ans.size() - 1);

        // not choose ith num
        helper(i+1, n, k, partial_ans, ans);

    }
}