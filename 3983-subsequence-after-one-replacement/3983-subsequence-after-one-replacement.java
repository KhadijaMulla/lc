
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = t.length();

        if (s.length() > n) {
            return false;
        }

        int[][] next = new int[n + 1][26];

        for (int c = 0; c < 26; c++) {
            next[n][c] = -1;
        }

        for (int i = n - 1; i >= 0; i--) {
            for (int c = 0; c < 26; c++) {
                next[i][c] = next[i + 1][c];
            }

            next[i][t.charAt(i) - 'a'] = i;
        }

        int p0 = 0;
        int p1 = -1;

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';

            int newP0 = -1;
            int newP1 = -1;

            if (p0 >= 0 && p0 < n) {
                int idx = next[p0][c];

                if (idx != -1) {
                    newP0 = idx + 1;
                }

                newP1 = p0 + 1;
            }

            if (p1 >= 0 && p1 < n) {
                int idx = next[p1][c];

                if (idx != -1) {
                    if (newP1 == -1 || idx + 1 < newP1) {
                        newP1 = idx + 1;
                    }
                }
            }

            p0 = newP0;
            p1 = newP1;
        }

        return p0 != -1 || p1 != -1;
    }
}
