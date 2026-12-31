class Solution {
    public int longestOnes(int[] nums, int k) {
        int i=0,j=0;
        int n=nums.length;
        int th=0;
        int max=0;
        while(j<n){
            if(nums[j]==1){
                j++;
                continue;
            }
            if(nums[j]==0 && th<k){
                j++;
                th++;
                continue;
            }
            max=Math.max(max,j-i);
            while(i<n && nums[i]==1){
                i++;
            }
            th--;
            i++;
        }
        max=Math.max(max,j-i);
        return max;

    }
}