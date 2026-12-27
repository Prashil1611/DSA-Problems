class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        boolean[] arr = new boolean[101];

        for (int i = 0; i < bulbs.size(); i++){
            int b = bulbs.get(i);
            arr[b] = !arr[b];
        }

        List<Integer> ans = new ArrayList<>();

        for (int i = 1; i <= 100; i++){
            if(arr[i]) ans.add(i);
        }

        return ans;
        
    }
}