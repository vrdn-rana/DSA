class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long sum=0;
        long[] a=new long[n];
        for(int i=0;i<n;i++){
            sum+=nums[i];
            a[i]=sum;
        }
        int ans=(int)10e7;
        int index=0;
        for(int i=0;i<n;i++){
            long avg1=a[i]/(i+1);
            long avg2=(n-1-i)==0?0:(sum-a[i])/(n-1-i);
            index=ans>Math.min(ans,Math.abs(avg1-avg2))?i:index;
            ans=Math.min(ans,(int)Math.abs(avg1-avg2));
        }
        return index;
    }
}