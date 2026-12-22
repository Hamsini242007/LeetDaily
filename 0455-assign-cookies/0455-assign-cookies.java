class Solution {
    public int findContentChildren(int[] g, int[] s) {
        if(s.length==0) return 0;
        // Arrays.sort(g);
        Arrays.sort(s);
        int count=0;
        for(int i=0;i<g.length;i++){
            for(int j=0;j<s.length;j++){
                if(s[j]>=g[i]){
                    count++;
                    s[j]=-1;
                    break;
                }
            }
        }
        return count;
    }
}