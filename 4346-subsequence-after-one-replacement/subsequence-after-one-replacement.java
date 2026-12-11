class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) {
            return false;
        }

        // pref[i]: earliest index in t where s[0..i] finishes matching
        int[] pref = new int[n];
        int tIdx = 0;
        for (int i = 0; i < n; i++) {
            char targetChar = s.charAt(i);
            while (tIdx < m && t.charAt(tIdx) != targetChar) {
                tIdx++;
            }
            if (tIdx < m) {
                pref[i] = tIdx;
                tIdx++;
            } else {
                for (int k = i; k < n; k++) {
                    pref[k] = Integer.MAX_VALUE;
                }
                break;
            }
        }

        // If the entire string s was matched in order, no replacement is needed
        if (pref[n - 1] != Integer.MAX_VALUE) {
            return true;
        }

        // suff[i]: latest index in t where s[i..n-1] starts matching
        int[] suff = new int[n];
        int rIdx = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            char targetChar = s.charAt(i);
            while (rIdx >= 0 && t.charAt(rIdx) != targetChar) {
                rIdx--;
            }
            if (rIdx >= 0) {
                suff[i] = rIdx;
                rIdx--;
            } else {
                for (int k = i; k >= 0; k--) {
                    suff[k] = -1;
                }
                break;
            }
        }

        // Try replacing character at index i in s
        for (int i = 0; i < n; i++) {
            int leftEnd = (i == 0) ? -1 : pref[i - 1];
            int rightStart = (i == n - 1) ? m : suff[i + 1];

            if (leftEnd != Integer.MAX_VALUE && rightStart != -1) {
                // Need at least one index k in t such that leftEnd < k < rightStart
                if (leftEnd + 1 < rightStart) {
                    return true;
                }
            }
        }

        return false;
    }
}