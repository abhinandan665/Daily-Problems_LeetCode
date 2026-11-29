class Solution {
    public int[] frequencySort(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        int i=0;
        while(map.size()>0){
        int maxNum=-101;
        int minFreq=101;
        for(Integer key:map.keySet()){
            if(map.get(key)<=minFreq){
                if(map.get(key)==minFreq){
                    if(maxNum<key){
                        maxNum=key;
                        minFreq=map.get(key);
                    }
                }
                else{
                    maxNum=key;
                    minFreq=map.get(key);
                }
            }
        }
        map.remove(maxNum);
        for(int j=0;j<minFreq;j++) nums[i++]=maxNum;
        }
        return nums;
    }
}