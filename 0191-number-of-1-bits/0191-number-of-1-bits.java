class Solution {
    public int hammingWeight(int n) {
        // return Integer.bitCount(n);
        int count=0;
        while(n!=0){
            // n=n&(n-1);
            // count++;
            //if((n&1)==1) count++;
            count+=(n&1);
            n=n>>1;
        }
        return count;
    }
}