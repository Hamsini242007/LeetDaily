class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans=new ArrayList<>();
        char[][] board=new char[n][n];
        for(int i=0;i<n;i++) Arrays.fill(board[i],'.');
        place(0,n,board,ans);
        return ans;
    }
    private void place(int i, int n,char[][] board,List<List<String>> ans){
        if(i==n){
            List<String> l=new ArrayList<>(n);
            for(int r=0;r<n;r++){
                l.add(new String(board[r]));
            }
            ans.add(l);
            return;
        }
        for(int j=0;j<n;j++){
            if(board[i][j]=='.' && check(i,j,board)){
                board[i][j]='Q';
                place(i+1,n,board,ans);
                board[i][j]='.';
            }
        }
    }
    private boolean check(int i,int j,char[][] board){
        // int r=i-1,c=j;
        // while(r>=0){
        //     if(board[r][c]=='Q') return false;
        //     r--;
        // }
        // r=i-1;
        // c=j-1;
        // while(r>=0 && c>=0){
        //     if(board[r][c]=='Q') return false;
        //     r--;
        //     c--;
        // }
        // r=i-1;
        // c=j+1;
        // while(r>=0 && c<board.length){
        //     if(board[r][c]=='Q') return false;
        //     r--;
        //     c++;
        // }
        for(int k=1;k<=i;k++){
            // if(board[i-k][j]=='Q') return false;
            // if(j-k>=0 && board[i-k][j-k]=='Q') return false;
            // if(j+k<board.length && board[i-k][j+k]=='Q') return false;
            if((board[i-k][j]=='Q') || (j-k>=0 && board[i-k][j-k]=='Q') || (j+k<board.length && board[i-k][j+k]=='Q')) return false;
        }
        return true;
    }
}