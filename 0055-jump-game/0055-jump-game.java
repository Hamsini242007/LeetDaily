class Solution {
    public boolean canJump(int[] nums) {
        int maxr=nums[0];
        for(int i=0;i<nums.length;i++){
            if(i>maxr) return false;
            // maxr=(i+nums[i]>maxr)?(i+nums[i]):maxr;
            maxr=Math.max(maxr,i+nums[i]);
        }
        return true;
    }
}