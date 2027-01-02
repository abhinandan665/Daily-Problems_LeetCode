class Solution {
    public int secondHighest(String s) {
        int max1=Integer.MIN_VALUE;
        int max2=Integer.MIN_VALUE;
        for(char ch:s.toCharArray()){
            if(ch>47 && ch<58){
                int num=ch-'0';
                if(num>max1){
                    max2=max1;
                    max1=num;
                }
                else if(num>max2 && num!=max1) max2=num;
            }
        }
        if(max2==Integer.MIN_VALUE) return -1;
        return max2;
    }
}