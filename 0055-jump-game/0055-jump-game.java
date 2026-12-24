class Solution {
    public boolean canJump(int[] nums) {
        int n=nums.length, maxr=nums[0];
        if(n==1) return true;
        for(int i=0;i<n;i++){
            if(i>maxr) break;
            maxr=(i+nums[i]>maxr)?(i+nums[i]):maxr;
            if(maxr>=n-1) return true;
        }
        return false;
    }
}