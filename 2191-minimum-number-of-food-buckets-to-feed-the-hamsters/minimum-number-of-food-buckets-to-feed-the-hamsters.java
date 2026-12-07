class Solution {
    public int minimumBuckets(String s) {
        int n=s.length();
        int i=0;
        int count=0;
        while(i<n){
            if(s.charAt(i)=='H'){
                if(i+1<n && s.charAt(i+1)=='.'){
                    count++;
                    i+=3;
                }
                else if(i-1>=0 && s.charAt(i-1)=='.'){
                    count++;
                    i+=1;
                }
                else{
                    return -1;
                }
            }
            else{
                i++;
            }
        }
        return count;
    }
}