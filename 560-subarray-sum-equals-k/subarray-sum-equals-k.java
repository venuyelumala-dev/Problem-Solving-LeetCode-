class Solution {
    public int subarraySum(int[] nums, int k) {
        int[] ps=new int[nums.length];
        ps[0]=nums[0];
        int count=0;
        if(ps[0]==k){
            count++;
        }
        for(int i=1;i<nums.length;i++){
            ps[i]=nums[i]+ps[i-1];
            if(ps[i]==k){
                count++;
            }
            for(int j=0;j<i;j++){
                if(ps[i]-ps[j]==k){
                    count++;
                }
            }
        }
        return count;
    }
}