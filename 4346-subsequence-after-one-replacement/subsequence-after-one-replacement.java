
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] prefix = new int[m + 1];
        int[] suffix = new int[m + 1];

        // Match s from left to right
        int i = 0;

        for (int j = 0; j < m; j++) {
            if (i < n && s.charAt(i) == t.charAt(j)) {
                i++;
            }
            prefix[j + 1] = i;
        }

        // Match s from right to left
        i = n - 1;

        for (int j = m - 1; j >= 0; j--) {
            if (i >= 0 && s.charAt(i) == t.charAt(j)) {
                i--;
            }
            suffix[j] = n - 1 - i;
        }

        // Try replacing each character of s
        for (int j = 0; j < m; j++) {
            int left = prefix[j];
            int right = suffix[j + 1];

            if (left + right >= n - 1) {
                return true;
            }
        }

        // Already a subsequence (no replacement needed)
        return prefix[m] == n;
    }
}
