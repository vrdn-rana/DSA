class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> mp=new HashMap<>();
        int n=nums.length;
        int m=operations.length;
        for(int i=0;i<n;i++){
            mp.put(nums[i],i);
        }
        for(int[] a:operations){
            int first=a[0];
            int second=a[1];
            int index=mp.get(first);
            nums[index]=second;
            mp.remove(first);
            mp.put(second,index);
        }
        return nums;
    }
}