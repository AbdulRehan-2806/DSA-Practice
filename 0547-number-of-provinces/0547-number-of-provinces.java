class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n;i++) adj.add(new ArrayList<>());
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(isConnected[i][j] == 1)
                {
                    adj.get(i).add(j);
                }
            }
        }
        boolean[] vis = new boolean[n];
        int cnt = 0;
        for(int i=0;i<n;i++)
        {
            if(!vis[i]){
                cnt++;
                dfs(i , adj, vis);
            }
        }
        return cnt;
    }
    static void dfs(int src , List<List<Integer>> adj , boolean[] vis)
    {
        vis[src] = true;
        for(int nbr : adj.get(src))
        {
            if(!vis[nbr]) dfs(nbr , adj , vis);
        }
    }
}