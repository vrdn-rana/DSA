class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        int n1 = s1.length();
        int n2 = s2.length();
        Boolean[][][] memo = new Boolean[n1 + 1][n2 + 1][2001];
        return dfs(s1, s2, 0, 0, 0, memo);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff, Boolean[][][] memo) {
        int n1 = s1.length();
        int n2 = s2.length();

        if (i == n1 && j == n2) {
            return diff == 0;
        }

        int offset = diff + 1000;
        if (memo[i][j][offset] != null) {
            return memo[i][j][offset];
        }

        boolean ans = false;

        // 1. Expand numeric prefix in s1
        if (i < n1 && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < n1 && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + num, memo)) {
                    ans = true;
                    break;
                }
            }
        }
        // 2. Expand numeric prefix in s2
        else if (j < n2 && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < n2 && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - num, memo)) {
                    ans = true;
                    break;
                }
            }
        }
        // 3. Both at letters and aligned
        else if (diff == 0) {
            if (i < n1 && j < n2 && s1.charAt(i) == s2.charAt(j)) {
                ans = dfs(s1, s2, i + 1, j + 1, 0, memo);
            }
        }
        // 4. s1 has extra wildcard length -> consume a letter from s2
        else if (diff > 0) {
            if (j < n2) {
                ans = dfs(s1, s2, i, j + 1, diff - 1, memo);
            }
        }
        // 5. s2 has extra wildcard length -> consume a letter from s1
        else {
            if (i < n1) {
                ans = dfs(s1, s2, i + 1, j, diff + 1, memo);
            }
        }

        memo[i][j][offset] = ans;
        return ans;
    }
}