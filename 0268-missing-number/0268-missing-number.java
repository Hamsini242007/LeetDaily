class Solution {
    public int missingNumber(int[] nums) {
        int n=nums.length,sum=0;
        int total=((n+1)*n)/2;
        for(int i=0;i<n;i++){
            sum+=nums[i];
        }
        return (total-sum);
    }
}