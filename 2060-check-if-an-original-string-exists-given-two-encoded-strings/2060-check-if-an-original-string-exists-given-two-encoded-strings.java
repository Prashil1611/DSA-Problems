
class Solution {

    HashSet<String> set = new HashSet<>();

    public boolean possiblyEquals(String s1, String s2) {

        set.clear();

        return helper(s1, s2, 0, 0, 0);
    }

    private boolean helper(String s1, String s2,
                           int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if (set.contains(key)) {
            return false;
        }

        set.add(key);

        // Process digits in s1
        int num = 0;

        for (int k = i; k < Math.min(i + 3, s1.length()); k++) {

            if (!Character.isDigit(s1.charAt(k))) {
                break;
            }

            num = num * 10 + (s1.charAt(k) - '0');

            if (helper(s1, s2, k + 1, j, diff + num)) {
                return true;
            }
        }

        // Process digits in s2
        num = 0;

        for (int k = j; k < Math.min(j + 3, s2.length()); k++) {

            if (!Character.isDigit(s2.charAt(k))) {
                break;
            }

            num = num * 10 + (s2.charAt(k) - '0');

            if (helper(s1, s2, i, k + 1, diff - num)) {
                return true;
            }
        }

        // s1 has extra wildcard characters
        if (diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            if (helper(s1, s2, i, j + 1, diff - 1)) {
                return true;
            }
        }

        // s2 has extra wildcard characters
        else if (diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            if (helper(s1, s2, i + 1, j, diff + 1)) {
                return true;
            }
        }

        // Both current characters are letters
        else if (diff == 0
                && i < s1.length()
                && j < s2.length()
                && s1.charAt(i) == s2.charAt(j)
                && Character.isLetter(s1.charAt(i))) {

            if (helper(s1, s2, i + 1, j + 1, 0)) {
                return true;
            }
        }

        return false;
    }
}
