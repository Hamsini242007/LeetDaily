class Solution {
    public List<List<String>> solveNQueens(int n) {
        boolean[][] board=new boolean[n][n];
        List<List<String>> ans=new ArrayList<>();
        place(0,n,board,ans);
        return ans;
    }
    private void place(int i, int n,boolean[][] board,List<List<String>> ans){
        if(i==n){
            List<String> l=new ArrayList<>();
            for(int r=0;r<n;r++){
                StringBuilder s=new StringBuilder();
                for(int c=0;c<n;c++){
                    s.append(board[r][c]?'Q':'.');
                }
                l.add(s.toString());
            }
            ans.add(l);
            return;
        }
        for(int j=0;j<n;j++){
            if(!board[i][j] && check(i,j,board)){
                board[i][j]=true;
                place(i+1,n,board,ans);
                board[i][j]=false;
            }
        }
    }
    private boolean check(int i,int j,boolean[][] board){
        int r=i-1,c=j;
        while(r>=0){
            if(board[r][c]) return false;
            r--;
        }
        r=i-1;
        c=j-1;
        while(r>=0 && c>=0){
            if(board[r][c]) return false;
            r--;
            c--;
        }
        r=i-1;
        c=j+1;
        while(r>=0 && c<board.length){
            if(board[r][c]) return false;
            r--;
            c++;
        }
        return true;
    }
}