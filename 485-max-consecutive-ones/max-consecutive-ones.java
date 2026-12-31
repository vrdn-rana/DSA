class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int i=0,j=0;
        int n=nums.length;
        int max=0;
        while(j<n){
            if(nums[j]==1){
                j++;
                continue;
            }
            max=Math.max(max,j-i);
            while(j<n && nums[j]!=1){
                j++;
            }
            i=j;
        }
        max=Math.max(max,j-i);
        return max;
    }
}