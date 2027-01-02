class Solution {
    public int secondHighest(String s) {

        HashSet<Integer> set = new HashSet<>();

        for (char c : s.toCharArray()){
            if(-1 == helper(c)) continue;
            set.add(helper(c));
        }

        if(set == null || set.size() < 2) return -1;

        int first = -1;
        int second = -1;

        for (int num : set){

            if(first == -1 || num > first){
                second = first;
                first = num;
            }
            else if(second == -1 || num > second){
                second = num;
            }

        }

        return second;
        
    }

    private int helper(char c){
        if(c == '0' || c == '1' || c == '2' || c == '3' || c == '4' ||
            c == '5' || c == '6' || c == '7' || c == '8' || c == '9'){
            return c - '0';
        }
        return -1;
    }
}