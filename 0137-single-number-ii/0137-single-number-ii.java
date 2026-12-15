class Solution {
    public int singleNumber(int[] nums) {
        // int ans=0;
        // for(int i=0;i<32;i++){
        //     int sum=0;
        //     for(int num :nums) sum+=(num>>>i)&1;
        //     if(sum%3!=0) ans|=(1<<i);
        // }
        // return ans;
        int once=0,twice=0;  
        for(int num:nums){
            once=(once^num) & ~twice;
            twice=(twice^num) & ~once;
        }
        return once;
    }
}