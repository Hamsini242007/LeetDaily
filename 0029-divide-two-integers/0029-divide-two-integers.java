class Solution {
    public int divide(int dividend, int divisor) {
        if(dividend==Integer.MIN_VALUE && divisor==-1) return Integer.MAX_VALUE;
        long q=0;
        boolean neg=(dividend<0) ^ (divisor<0);
        long a=Math.abs((long) dividend);
        long b=Math.abs((long) divisor);
        // while(a>=b){
        //     long temp=b;
        //     long mul=1;
        //     while(a>=(temp<<1)){
        //         temp<<=1;
        //         mul<<=1;
        //     }
        //     a-=temp;
        //     q+=mul;
        // }
        long remainder=a;
        for(int i=31;i>=0;i--){
            if(remainder>>i>= b){
                remainder-=(b<<i);
                q+=(1L<<i);
            }
        }
        return neg?(int)-q:(int)q;
    }
}