class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer>stack=new Stack<>();
        HashMap<Integer,Integer>h=new HashMap<>();
        for(int num:nums2){
            while(!stack.isEmpty() && num>stack.peek()){
                int p=stack.pop();
                h.put(p,num);
            }
            stack.push(num);
        }
        int[] ans=new int[nums1.length];
        for(int i=0;i<nums1.length;i++){
            ans[i]=h.getOrDefault(nums1[i],-1);
        }
        return ans;
    }
}