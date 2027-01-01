class Solution {
    public int strStr(String haystack, String needle) {

        List<Integer> indices = new ArrayList<>();

        char firstChar = needle.charAt(0);

        for (int i = 0; i < haystack.length(); i++){
            char c = haystack.charAt(i);
            if(c == firstChar) indices.add(i);
        }

        for (int i : indices){
            if(haystack.length()-i < needle.length()) break;
            if(haystack.substring(i, i + needle.length()).equals(needle)) return i;
        }

        return -1;
        
    }
}