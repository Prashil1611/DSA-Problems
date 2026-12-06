class Solution {
    public int numPairsDivisibleBy60(int[] time) {

        int cnt = 0;
        int n = time.length;
        int[] freq = new int[60];

        for (int i = 0; i < n; i++){

            int rem = time[i] % 60;

            int compliment = (60  - rem) % 60;

            cnt += freq[compliment];

            freq[rem]++;

        }

        return cnt;
        
    }
}