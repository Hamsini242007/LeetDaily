class Solution {
    public int mySqrt(int x) {
        if(x<2) return x;
        long i=x;
        // for(i=0;i*i<=x;i++) continue;
        // return (int)i-1;
        while(i*i>x) i=(i+x/i)/2;
        return (int)i;
    }
}