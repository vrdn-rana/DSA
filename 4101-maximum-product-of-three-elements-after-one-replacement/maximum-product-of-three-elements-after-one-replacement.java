class Solution {
    public long maxProduct(int[] nums) {
        long max1 = 0; // Largest absolute value
        long max2 = 0; // Second largest absolute value

        for (int val : nums) {
            long absVal = Math.abs((long) val);
            if (absVal >= max1) {
                max2 = max1;
                max1 = absVal;
            } else if (absVal > max2) {
                max2 = absVal;
            }
        }

        long bound = 100_000L;
        return max1 * max2 * bound;
    }
}