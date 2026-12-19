class Solution {
    public int rob(int[] nums) {
        int [] dp=new int [nums.length];
        Arrays.fill(dp,-1);
        return find(nums,0,dp);
    }
    int find(int [] nums,int i,int [] dp){
        if(i>=nums.length){
            return 0;
        }
        if(dp[i]!=-1){
            return dp[i];
        }
        return dp[i]=Math.max(nums[i]+find(nums,i+2,dp),find(nums,i+1,dp));
    }
}