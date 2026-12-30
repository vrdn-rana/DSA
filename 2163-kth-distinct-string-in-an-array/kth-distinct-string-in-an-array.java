class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashMap <String,Integer> mp=new LinkedHashMap<>();
        int n=arr.length;
        for(int i=0;i<n;i++){
            mp.merge(arr[i],1,Integer::sum);
        }
        String ans=new String();
        int i=0;
        for(String str:mp.keySet()){
            System.out.println(str+": "+mp.get(str));
            int value=mp.get(str);
            if(value==1){
                i++;
            }
            if(i==k){
                ans=str;
                break;
            }
        }
        return ans;
    }
}