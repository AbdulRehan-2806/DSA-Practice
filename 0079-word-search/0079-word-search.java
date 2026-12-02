class Solution {
    public int[] dx = new int[]{-1 , 0 , 1 , 0};
    public int[] dy = new int[]{0 , -1 , 0 , 1};
    public boolean exist(char[][] board, String word) {
        int n = board.length;
        int m = board[0].length;
        boolean[][] vis = new boolean[n][m];
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                if(dfs(board , n , m , word ,vis, i , j , new StringBuilder("")))
                    return true;
            }
        }
        return false;
    }
    public boolean dfs(char[][] arr , int n , int m , String w ,boolean[][] vis, int r , int c , StringBuilder sb)
    {
        vis[r][c] = true;
        sb.append(arr[r][c]);
        if(!w.startsWith(sb.toString()))
        {
            vis[r][c] = false;
            sb.deleteCharAt(sb.length()-1);
            return false;
        }
        if(sb.toString().equals(w)) return true;
        for(int i=0;i<4;i++)
        {
            int x = r+dx[i];
            int y = c+dy[i];
            if(x<0 || x>=n || y<0 || y>=m || vis[x][y]) continue;
            if(dfs(arr , n , m , w, vis, x , y , sb)) return true;
        }
        vis[r][c] = false;
        sb.deleteCharAt(sb.length()-1);
        return false;
    }
}