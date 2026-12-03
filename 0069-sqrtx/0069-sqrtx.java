class Solution {
    public int mySqrt(int x) {
        if(x<2) return x;
        long i;
        for(i=0;i*i<=x;i++) continue;
        return (int)i-1;
    }
}