class Solution {
    static int ans;
    public int getMaximumGold(int[][] grid) {

        boolean[][] visited=new boolean[grid.length][grid[0].length];
         ans=Integer.MIN_VALUE;
        for(int i=0;i<grid.length;i++)
        {
            for(int j=0;j<grid[0].length;j++)
            {
                if(grid[i][j] !=0)
                {
                    //visited[i][j]=true;
                helper(i,j,visited,grid,0);
                }
            }
        }

        return ans!=Integer.MIN_VALUE ? ans:0;
    }

    public static int helper(int r,int c, boolean[][] visited,int[][] grid, int cursum)
    {
        if(r>=grid.length || r<0 || c>=grid[0].length || c<0 || grid[r][c]==0 || visited[r][c])
        {
            ans=Math.max(ans,cursum);
            return 0;
        }
         
        visited[r][c]=true;
        int up=helper(r-1,c,visited,grid,cursum+grid[r][c]);
        int down=helper(r+1,c,visited,grid,cursum+grid[r][c]);
        int left=helper(r,c-1,visited,grid,cursum+grid[r][c]);
        int right=helper(r,c+1,visited,grid,cursum+grid[r][c]);

        visited[r][c]=false;
        int best=Math.max(Math.max(up,down),Math.max(left,right));
        return best;
    }

}