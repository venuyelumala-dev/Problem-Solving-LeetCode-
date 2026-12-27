class Solution {
    public boolean canPartition(int[] nums) {
       
        int sum=0;
       for(int i=0;i<nums.length;i++){
        sum+=nums[i];
       } 
       if(sum%2!=0){
        return false;
       }
       int target=sum/2;
        int [][]dp=new int[nums.length+1][target+1];
        for(int i=0;i<nums.length;i++){
            Arrays.fill(dp[i],-1);
        }
        
      return subsetSum(0,target,nums,dp);

    }
    public static boolean subsetSum(int i,int target,int[] nums,int[][]dp){
        if(i>=nums.length){
            return false;
        }
          if(target==0){
            return true;
          }
          if(dp[i][target]!=-1){
            return dp[i][target]==1?true:false;
          }
          if(nums[i]<=target){
             dp[i][target]=subsetSum(i+1,target-nums[i],nums,dp) || subsetSum(i+1,target,nums,dp)?1:0;
          }
          else dp[i][target]=subsetSum(i+1,target,nums,dp) == true ? 1 : 0;
          return dp[i][target] == 1;
    }
}