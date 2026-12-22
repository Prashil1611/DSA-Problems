class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        for (char c : s.toCharArray()){
            freq[c - 'a']++;
        }

        int d = 0;
        for (int i = 0; i < 26; i++){
            if(freq[i] != 0) d++;
        }
        Arrays.sort(freq);

        if(k >= d) return 0;

        int deleted = d - k;

        int sum = 0;

        for (int i = 0; i < 26; i++){

            if(deleted > 0 && freq[i] > 0){
                sum += freq[i];
                deleted--;
            }
        }

        return sum;
        
        
        
    }
}