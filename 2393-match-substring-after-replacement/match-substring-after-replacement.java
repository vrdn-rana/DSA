class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        if (m > n) return false;

        boolean[][] allowed = new boolean[128][128];
        for (char[] pair : mappings) {
            allowed[pair[0]][pair[1]] = true;
        }

        for (int start = 0; start <= n - m; start++) {
            boolean ok = true;
            for (int j = 0; j < m; j++) {
                char targetChar = sub.charAt(j);
                char sChar = s.charAt(start + j);
                if (targetChar != sChar && !allowed[targetChar][sChar]) {
                    ok = false;
                    break;
                }
            }
            if (ok) return true;
        }

        return false;
    }
}