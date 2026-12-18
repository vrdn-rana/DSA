class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNum = new long[n];
        long[] prefCost = new long[n];

        prefNum[0] = nums[0];
        prefCost[0] = cost[0];
        for (int i = 1; i < n; i++) {
            prefNum[i] = prefNum[i - 1] + nums[i];
            prefCost[i] = prefCost[i - 1] + cost[i];
        }

        long totalCost = prefCost[n - 1];

        // dp[i] = minimum cost to divide nums[0..i-1] into subarrays
        long[] dp = new long[n + 1];
        java.util.Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;

        for (int i = 1; i <= n; i++) {
            long numPrefix = prefNum[i - 1];
            long costPrefix = prefCost[i - 1];
            for (int j = 0; j < i; j++) {
                long prevCostPrefix = (j == 0) ? 0 : prefCost[j - 1];
                long subCost = costPrefix - prevCostPrefix;
                long suffixCost = totalCost - prevCostPrefix;
                long candidate = dp[j] + numPrefix * subCost + k * suffixCost;
                if (candidate < dp[i]) {
                    dp[i] = candidate;
                }
            }
        }

        return dp[n];
    }
}