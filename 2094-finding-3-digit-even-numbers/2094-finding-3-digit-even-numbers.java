class Solution {
    public int[] findEvenNumbers(int[] digits) {
        int n=digits.length;
        Set<Integer> set=new HashSet<>();
        for(int i=0;i<n;i++){
            if(digits[i]==0) continue;
            for(int j=0;j<n;j++){
                if(i==j) continue;
                for(int k=0;k<n;k++){
                    if(k==i || k==j || digits[k]%2!=0) continue;
                    int dig=digits[i]*100+digits[j]*10+digits[k];
                    set.add(dig);
                }
            }
        }
        int[] ans=new int[set.size()];
        int ind=0;
        for(int num:set){
            ans[ind++]=num;
        }
        Arrays.sort(ans);
        return ans;
    }
}