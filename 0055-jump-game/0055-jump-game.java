class Solution {
    public boolean canJump(int[] nums) {
        int n=nums.length, maxr=nums[0];
        if(n==1) return true;
        for(int i=0;i<n;i++){
            if(i>maxr) return false;
            maxr=(i+nums[i]>maxr)?(i+nums[i]):maxr;
        }
        return true;
    }
}