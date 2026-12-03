class Solution {
    public int minRange(int a, int b, int c) {
       int ans=Math.max(a,Math.max(b,c))-Math.min(a,Math.min(b,c));
        ans=Math.min(ans,b+c-Math.min(b,c));
        ans=Math.min(ans,a+c-Math.min(a,c));
        ans=Math.min(ans,a+b-Math.min(a,b));
        return ans;
    }
}