class Solution {
    public int hammingWeight(int n) {
        // return Integer.bitCount(n);
        int count=0;
        while(n!=0){
            //1
            // n=n&(n-1);
            // count++;
            //2
            //if((n&1)==1) count++;
            //3
            count+=(n&1);
            //for both 2&3
            n=n>>1;
        }
        return count;
    }
}