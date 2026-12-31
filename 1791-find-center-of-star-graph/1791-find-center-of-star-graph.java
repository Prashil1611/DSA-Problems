class Solution {
    public int findCenter(int[][] edges) {

        int n = edges.length;

        int[] freq = new int[n+2];

        for (int i = 0; i < n; i++){
            freq[edges[i][0]]++;
            freq[edges[i][1]]++;
        }

        int ans = 0;
        for (int i = 0; i < freq.length; i++){
            System.out.print(freq[i]+" ");
            if(freq[i] > ans){
                ans = i;
            }
            
        }

        return ans;
        
    }
}