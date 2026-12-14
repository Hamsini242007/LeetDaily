class Solution {
    public int minBitFlips(int start, int goal) {
        // return Integer.bitCount(start^goal);
        int diff=start^goal;
        int flips=0;
        while(diff!=0){
            diff &= (diff-1);
            flips++;
        }
        return flips;
    }
}