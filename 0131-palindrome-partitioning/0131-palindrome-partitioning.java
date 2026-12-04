class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans=new ArrayList<>();
        backtrack(0,s,new ArrayList<>(),ans);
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
    private boolean palindrome(String s){
        int n=s.length();
        for(int i=0;i<n/2;i++){
            if(s.charAt(i)!=s.charAt(n-i-1)) return false;
        }
        return true;
    }
}