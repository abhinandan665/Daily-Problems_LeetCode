class Solution {
    public int fun(int n,int r){
        long res=1;
        for(int i=0;i<Math.min(r,n-r);i++){
            res=res*(n-i)/(i+1);
        }
        return (int)res;
    }
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans=new ArrayList<>();
        for(int j=1;j<=numRows;j++){
            List<Integer> alist=new ArrayList<>();
            for(int i=0;i<j;i++){
                int a=fun(j-1,i);
                alist.add(a);
            }
            ans.add(alist);
        }
        return ans;
    }
}