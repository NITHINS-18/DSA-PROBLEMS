class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
      int n= gas.length;
        int sum1=0;
        int sum2=0;
        int total=0;
        for(int i=0;i<n;i++){
            int a = gas[i] - cost[i];
            sum1+=a;
            sum2+=a;
        if(sum2<0){
            total = i+1;
            sum2=0;
           }
        }  
        if(sum1<0){
            return -1;
        }
        return total;
    }
}