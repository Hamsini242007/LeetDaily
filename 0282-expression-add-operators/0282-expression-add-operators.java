class Solution {
    public List<String> addOperators(String num, int target) {
        List<String> ans=new ArrayList<>();
        StringBuilder sub=new StringBuilder();
        backtrack(0,0,0,sub,num,target,ans);
        return ans;
    }
    private void backtrack(long val,long last,int index,StringBuilder sub,String num, int target,List<String> ans){
        if(index==num.length()){
            if(val==target) ans.add(sub.toString());
            return;
        }
        long curr=0;
        int len=sub.length();
        for(int i=index;i<num.length();i++){
            if(i>index && num.charAt(index)=='0') break;
            curr= curr*10+(num.charAt(i)-'0');
            String digits =num.substring(index,i+1);

            if(index==0){
                sub.append(digits);
                backtrack(curr,curr,i+1,sub,num,target,ans);
                sub.setLength(len);
                continue;
            }
            sub.append('+').append(digits);
            backtrack(curr+val,curr,i+1,sub,num,target,ans);
            sub.setLength(len);

            sub.append('-').append(digits);
            backtrack(val-curr,-curr,i+1,sub,num,target,ans);
            sub.setLength(len);

            sub.append('*').append(digits);
            long newlast=last*curr;
            backtrack(val-last+newlast,newlast,i+1,sub,num,target,ans);
            sub.setLength(len);
        }
    }
}