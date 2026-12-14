class Solution {
    public boolean exist(char[][] board, String word) {
        boolean[][] visited=new boolean[board.length][board[0].length];

        for(int i=0;i<board.length;i++)
        {
            for(int j=0;j<board[0].length;j++)
            {
                
                if(search(i,j,board,word,0,visited))
                return true;
            }
        }
        return false;
    }

    public static boolean search(int row, int c, char[][] board, String word,int index,boolean[][] visited)
    {

        
        if(index==word.length())
        return true;
        if(row>=board.length || row<0 || c>=board[0].length || c< 0 )
        return false;


        if(board[row][c]!= word.charAt(index) || visited[row][c])
        return false;

        else
        visited[row][c]=true;
        if(board[row][c]==word.charAt(index))
        {
            boolean found=true && (search(row+1,c,board,word,index+1,visited) ||
            search(row-1,c,board,word,index+1,visited)||search(row,c+1,board,word,index+1,visited)
            || search(row,c-1,board,word,index+1,visited));
            visited[row][c]=false;
            return found;
        }
        return false;
    }
   
}