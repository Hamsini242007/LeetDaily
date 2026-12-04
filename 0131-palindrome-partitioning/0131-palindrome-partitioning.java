class Solution {
    public List<List<String>> partition(String s) {
        int n=s.length();
        boolean[][] dp=new boolean[n][n];
        for(int start=n-1;start>=0;start--){
            for(int end=start;end<n;end++){
                if(s.charAt(start)==s.charAt(end)&& (end-start<=2 || dp[start+1][end-1])){
                    dp[start][end]=true;
                }
            }
        }
        List<List<String>> ans=new ArrayList<>();
        //backtrack(0,s,new ArrayList<>(),ans);
        backtrack2(0,s,new ArrayList<>(),ans,dp);
        return ans;
    }
    private void backtrack(int start,String s,List<String> curr,List<List<String>> ans){
        if(start==s.length()){
            ans.add(new ArrayList<>(curr));
            return;
        }
        for(int i=start;i<s.length();i++){
            String sub=s.substring(start,i+1);
            if(palindrome(sub)){
                curr.add(sub);
                backtrack(i+1,s,curr,ans);
                curr.remove(curr.size()-1);
            }
        }
    }
    private void backtrack2(int start,String s,List<String> curr,List<List<String>> ans,boolean[][] dp){
        if(start==s.length()){
            ans.add(new ArrayList<>(curr));
            return;
        }
        for(int end=start;end<s.length();end++){
            if(dp[start][end]){
                curr.add(s.substring(start,end+1));
                backtrack2(end+1,s,curr,ans,dp);
                curr.remove(curr.size()-1);
            }
        }
    }
    private boolean palindrome(String s){
        int n=s.length();
        for(int i=0;i<n/2;i++){
            if(s.charAt(i)!=s.charAt(n-i-1)) return false;
        }
        return true;
    }
}