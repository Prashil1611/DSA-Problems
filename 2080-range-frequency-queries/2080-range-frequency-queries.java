class RangeFreqQuery {

    Map<Integer, List<Integer>> map;

    public RangeFreqQuery(int[] arr) {
        
        map = new HashMap<>();

        for (int i = 0; i < arr.length; i++){
            map.putIfAbsent(arr[i], new ArrayList<>());
            map.get(arr[i]).add(i);
        }

    }
    
    public int query(int left, int right, int value) {
        
        if(!map.containsKey(value)) return 0;

        int start = lowerBound(map.get(value), left);
        int end = upperBound(map.get(value), right);

        return end - start;

    }

    private int lowerBound(List<Integer> list, int target){

        int low = 0;
        int high = list.size();

        while(low < high){

            int mid = low + (high-low) / 2;

            if(list.get(mid) < target){
                low = mid + 1;
            }
            else{
                high = mid;
            }
        }

        return low;
    }

    private int upperBound(List<Integer> list, int target){

        int low = 0;
        int high = list.size();

        while(low < high){

            int mid = low + (high-low) / 2;

            if(list.get(mid) <= target){
                low = mid + 1;
            }
            else{
                high = mid;
            }
        }

        return low;
    }
}

/**
 * Your RangeFreqQuery object will be instantiated and called as such:
 * RangeFreqQuery obj = new RangeFreqQuery(arr);
 * int param_1 = obj.query(left,right,value);
 */