class Solution {
    public void solveSudoku(char[][] board) {
        backtrack(board);
        return;
    }

    private boolean backtrack(char[][] board){
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(board[i][j]=='.'){
                    int sr=(i/3)*3;
                    int sc=(j/3)*3;
                    for(char n='1';n<='9';n++){
                        if(check(board,n,i,j,sr,sc)){
                            board[i][j]=n;
                            if(backtrack(board)) return true;
                            board[i][j]='.';
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }
    public boolean check(char[][] board,char n,int i,int j,int r,int c){
        for(int k=0;k<9;k++){
            if(n==board[i][k] || n==board[k][j] || n==board[r+(k/3)][c+(k%3)]) return false;
        }
        return true;
    }

}