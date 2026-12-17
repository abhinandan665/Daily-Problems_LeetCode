class Solution {
    public int lengthOfLastWord(String s) {
        boolean isword=false;
        int ans=0;
        for(int i=s.length()-1;i>=0;i--){
            if(isword && s.charAt(i)==' ') break;
            if(s.charAt(i)!=' ') isword=true;
            if(isword) ans++;
        }
        return ans;
    }
}