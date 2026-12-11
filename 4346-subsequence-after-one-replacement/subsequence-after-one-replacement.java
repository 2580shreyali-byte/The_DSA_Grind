class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();

        int[] left = new int[m];
        int[] right = new int[m];

        int j = 0;

        // Earliest matching positions from left
        for (int i = 0; i < m; i++) {
            while (j < n && t.charAt(j) != s.charAt(i)) {
                j++;
            }

            if (j == n) {
                left[i] = -1;
            } else {
                left[i] = j++;
            }
        }

        j = n - 1;

        // Latest matching positions from right
        for (int i = m - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }

            if (j < 0) {
                right[i] = -1;
            } else {
                right[i] = j--;
            }
        }

        // Try replacing each character of s
        for (int i = 0; i < m; i++) {
            int prev = (i == 0) ? -1 : left[i - 1];
            int next = (i == m - 1) ? n : right[i + 1];

            if ((i == 0 || prev != -1) &&
                (i == m - 1 || next != -1) &&
                prev + 1 < next) {
                return true;
            }
        }

        return false;
    }
}