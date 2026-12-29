class Solution {
    public int maxSubArray(int[] nums) {
        int ans = Integer.MIN_VALUE;
        int sum=0;
        for(int n : nums){
            sum = Math.max(n,sum+n);
            ans = Math.max(ans,sum);
        }
        return ans;
    }
}