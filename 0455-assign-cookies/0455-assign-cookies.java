class Solution {
    public int findContentChildren(int[] g, int[] s) {
        if(s.length==0) return 0;
        Arrays.sort(s);
        Arrays.sort(g);
        int i=0,j=0,m=g.length,n=s.length,count=0;
        while(i<m && j<n){
            if(s[j]>=g[i]){
                count++;
                s[j]=-1;
                i++;
                j++;
            }else{
                j++;
            }
        }
        // for(int i=0;i<g.length;i++){
        //     for(int j=0;j<s.length;j++){
        //         if(s[j]>=g[i]){
        //             count++;
        //             s[j]=-1;
        //             break;
        //         }
        //     }
        // }
        return count;
    }
}