class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer>map=new HashMap<>();
        map.put(0,1);
        int csum=0;
        int c=0;
        for(int n:nums){
            csum+=n;
            if(map.containsKey(csum-k)){
                c+=map.get(csum-k);
            }
            map.put(csum,map.getOrDefault(csum,0)+1);
        }
        return c;
    }
}