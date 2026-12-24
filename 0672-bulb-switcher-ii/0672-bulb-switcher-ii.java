class Solution {
    public int flipLights(int n, int presses) {

        if (presses == 0) return 1;
        if (n == 1) return 2;
        if (n == 2 && presses == 1) return 3;
        if (n == 2 || presses == 1) return 4;
        if (presses == 2) return 7;
        if (presses > 2) return 8;

        // List<Integer> list = new ArrayList<>();

        // if(n == 1) return 2;

        // for (int i = 0; i < n; i++){

        //     int a = 3 * i + 1;

        //     if(a < n){
        //         list.add(a);
        //     }

        // }

        // int s = list.size();

        // int ans = n - s + 2;

        // return ans;

        return 2;
    }
}