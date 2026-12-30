class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> p_ans = new ArrayList<>();

        helper(k, n, 1, p_ans, ans);

        return ans;
        
    }

    private void helper(int k, int n, int i, List<Integer> p_ans, List<List<Integer>> ans){

        // base case
        if(n == 0 && p_ans.size() == k){
            ans.add(new ArrayList<>(p_ans));
            return;
        }

        // invalid case
        if(n < 0 || p_ans.size() > k || i > 9) return;

        // choose i
        p_ans.add(i);
        helper(k, n-i, i+1, p_ans, ans);
        p_ans.remove(p_ans.size() - 1);

        // not choose i
        helper(k, n, i+1, p_ans, ans);

    }


}