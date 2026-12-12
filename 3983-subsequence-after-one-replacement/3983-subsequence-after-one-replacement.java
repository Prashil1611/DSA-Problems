class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int i = 0;       // matched without replacement
        int j = 0;       // matched with at most one replacement

        for (int k = 0; k < t.length(); k++) {

            char ch = t.charAt(k);

            // Try to match the next character normally
            if (j < s.length() && s.charAt(j) == ch) {
                j++;
            }

            // Use one replacement if needed
            j = Math.max(j, i + 1);

            if (j == s.length()) {
                return true;
            }

            // Match without replacement
            if (i < s.length() && s.charAt(i) == ch) {
                i++;
            }
        }

        return false;
    }
}