import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereqMask = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            prereqMask[v] |= (1 << u);
        }

        int fullMask = (1 << n) - 1;
        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1);
        dp[fullMask] = 0;

        return dfs(0, fullMask, prereqMask, score, dp, n);
    }

    private int dfs(int mask, int fullMask, int[] prereqMask, int[] score, int[] dp, int n) {
        if (dp[mask] != -1) {
            return dp[mask];
        }

        int pos = Integer.bitCount(mask) + 1;
        int best = 0;

        for (int u = 0; u < n; u++) {
            if ((mask & (1 << u)) == 0 && (prereqMask[u] & mask) == prereqMask[u]) {
                int profit = score[u] * pos + dfs(mask | (1 << u), fullMask, prereqMask, score, dp, n);
                if (profit > best) {
                    best = profit;
                }
            }
        }

        dp[mask] = best;
        return best;
    }
}