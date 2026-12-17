class Solution {
    public int divide(int dividend, int divisor) {
        if(dividend==Integer.MIN_VALUE && divisor==-1) return Integer.MAX_VALUE;
        long q=0;
        long a=dividend, b=divisor;
        if(a<0) a=-a;
        if(b<0) b=-b;
        long remainder=a;
        for(int i=31;i>=0;i--){
            if(remainder>>i>= b){
                remainder-=(b<<i);
                q+=(1<<i);
            }
        }
        if((dividend<0) ^ (divisor<0)) return (int)-q;
        return (int)q;
    }
}