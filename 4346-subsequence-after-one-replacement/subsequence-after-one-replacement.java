class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int i = 0;
        int j = 0;

        for (int k = 0; k < m; k++) {
            char ch = t.charAt(k);

            int newI = i;
            int newJ = j;

            // Match without replacement
            if (i < n && s.charAt(i) == ch) {
                newI = i + 1;
            }

            // Match with one replacement already used
            if (j < n && s.charAt(j) == ch) {
                newJ = Math.max(newJ, j + 1);
            }

            // Use replacement at the current character
            if (i < n) {
                newJ = Math.max(newJ, i + 1);
            }

            i = newI;
            j = newJ;
        }

        return Math.max(i, j) == n;
    }
}
