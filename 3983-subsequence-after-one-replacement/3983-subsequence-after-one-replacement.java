
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int i = 0;
        int j = 0;

        if (n > t.length()) {
            return false;
        }

        int withoutChange = 0;
        int withChange = 0;

        while (j < t.length()) {

            // Match using the replacement-allowed pointer
            if (withChange < n &&
                s.charAt(withChange) == t.charAt(j)) {
                withChange++;
            }

            // Reserve one position for replacement
            withChange = Math.max(withChange, withoutChange + 1);

            // Match without replacement
            if (withoutChange < n &&
                s.charAt(withoutChange) == t.charAt(j)) {
                withoutChange++;
            }

            j++;
        }

        return withChange >= n;
    }
}
