class Solution {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder(s);
        int i=0;
        while(i<sb.length()-1){
            if(Math.abs(sb.charAt(i)-sb.charAt(i+1))%24==1){
                sb.deleteCharAt(i);
                sb.deleteCharAt(i);
                i--;
                if(i<0) i=0;
            }
            else i++;
        }
        return sb.toString();
    }
}