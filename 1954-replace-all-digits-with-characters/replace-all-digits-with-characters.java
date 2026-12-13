class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder(s);
        int n=sb.length();
        for(int i=1;i<n;i++){
            char ch=sb.charAt(i);
            if(!(ch>='a' && ch<='z')){
                int a=sb.charAt(i-1);
                int b=Integer.parseInt(sb.charAt(i)+"");
                System.out.println(a+" "+b);
                sb.setCharAt(i,(char)(a+b));
            }
        }
        return sb.toString();
    }
}