class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int[] mark=new int[n];
        int cnt=0;
        for(int i=0;i<n;i++){
            int v=lights[i];
            if(v==0) continue;
            for(int j=Math.max(0,i-v);j<=Math.min(n-1,i+v);j++){
                if(mark[j]==0){
                    mark[j]=1;
                    cnt++;
                    if(cnt==n) return 0;
                }
            }
        }
        int ans=0;
        for(int i=0;i<n;i++){
            if(mark[i]==0){
                ans++;
                i+=2;
            }
        }
        return ans;
    }
}