class Solution {
    public boolean canJump(int[] nums) {
        boolean canReach=false;
        int reach=0;

        for(int i=0;i<nums.length;i++){
                    if(i>reach){
            return false;
        }
            reach=Math.max(nums[i]+i,reach);
            if(reach>=nums.length-1){
                canReach=true;
            }
        }
        return canReach;
    }
}