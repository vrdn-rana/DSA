class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        int i=0,j=0;
        int n=nums.length;
        long max=0,sum=0;
        HashSet<Integer> set=new HashSet<>();
        while(j<n){
            while(set.contains(nums[j])){
                set.remove(nums[i]);
                sum-=nums[i];
                i++;
            }
            set.add(nums[j]);
            sum+=nums[j];
            if(j-i==k-1){
                max=Math.max(max,sum);
                set.remove(nums[i]);
                sum-=nums[i];
                i++;
            }
            j++;
        }
        return max;
    }
}