class Solution {
    static int[] dx = {0,0,-1,1};
    static int[] dy = {-1,1,0,0};
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] vis = new boolean[n][m];
        int cnt = 0;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                if(grid[i][j] == '1' && !vis[i][j])
                {
                    dfs(i,j,grid , vis, n , m);
                    cnt++;
                }
            }
        }
        return cnt;
    }
    static void dfs(int i , int j , char[][] arr , boolean[][] vis, int n , int m)
    {
        vis[i][j] = true;
        for(int x=0;x<4;x++)
        {
            int ii = i+dx[x];
            int jj = j+dy[x];
            if(ii < 0 || ii >= n || jj<0 || jj>=m || vis[ii][jj] ||arr[ii][jj] == '0') continue;
            dfs(ii,jj,arr,vis,n,m);
        }
    }
}