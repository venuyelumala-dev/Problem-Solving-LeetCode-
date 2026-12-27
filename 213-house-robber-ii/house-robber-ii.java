class Solution {
    public int rob(int[] nums) {

        int n=nums.length;
                int[] dp1=new int[n];
                 int[] dp2=new int[n];
                Arrays.fill(dp1,-1);
                 Arrays.fill(dp2,-1);
        if(n==0){
            return 0;
        }
        else if(n==1){
            return nums[0];
        }
        
        int max1=solve(0,n-1,nums,dp1);
        int max2=solve(1,n,nums,dp2);
        return Math.max(max1,max2);
        
    }
    public static int solve(int i,int n,int[] nums,int[]dp){
        if(i>=n){
            return 0;
        }
        if(dp[i]!=-1){
            return dp[i];
        }
        
        return dp[i]=Math.max(nums[i]+solve(i+2,n,nums,dp),solve(i+1,n,nums,dp));
    }
}