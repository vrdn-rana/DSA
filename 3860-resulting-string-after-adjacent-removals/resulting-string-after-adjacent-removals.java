class Solution {
    public String resultingString(String s) {
        if(s.length()==1) return s;
        StringBuilder sb=new StringBuilder();
        sb.append(s.charAt(0));
        for(int i=1;i<s.length();i++){
            char ch=sb.length()==0?'0':sb.charAt(sb.length()-1);
            int a=Math.abs((int)ch-(int)s.charAt(i));
            if(a==1||a==25){
                sb.deleteCharAt(sb.length()-1);
            }
            else{
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
}