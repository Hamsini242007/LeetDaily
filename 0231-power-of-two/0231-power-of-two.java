class Solution {
    public boolean isPowerOfTwo(int n) {
        return n>0 && (n&(n-1))==0;
        // return n>0 && (Math.pow(2,30)%n)==0;
        // return n>0 && (1073741824%n)==0;
    }
}