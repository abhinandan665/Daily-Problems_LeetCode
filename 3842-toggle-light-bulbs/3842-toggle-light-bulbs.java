class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Collections.sort(bulbs);
        List<Integer> ans=new ArrayList<>();
        int n=bulbs.size();
        if(n==0) return ans;
        if(n==1){
            ans.add(bulbs.get(0));
            return ans;
        } 
        int i=0;
        while(i<n){
            int num=bulbs.get(i);
            int j=i+1;
            int cnt=1;
            while(j<n && num==bulbs.get(j)){
                cnt++;
                j++;
            }
            if(cnt%2!=0) ans.add(num);
            i=i+cnt;
        }
        return ans;
    }
}