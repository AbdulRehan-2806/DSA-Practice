class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        int sz = times.length;
        List<List<int[]>> adj = new ArrayList<>();
        for(int i=0;i<=n;i++)
        {
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<sz;i++)
        {
            int src = times[i][0];
            int dest = times[i][1];
            int wt = times[i][2];
            adj.get(src).add(new int[]{dest,wt});
        }
        int[] dist = new int[n+1];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->{
            return Integer.compare(a[0],b[0]);
        });
        Arrays.fill(dist , Integer.MAX_VALUE);
        dist[k] = 0;
        pq.offer(new int[]{0,k});
        while(!pq.isEmpty())
        {
            int[] it = pq.poll();
            int distFromSrc = it[0];
            int node = it[1];
            for(int[] nbrInfo : adj.get(node))
            {
                int nbr = nbrInfo[0];
                int wt = nbrInfo[1];
                int prevDist = dist[nbr];
                int newDist = distFromSrc + wt;
                if(newDist < prevDist)
                {
                    pq.offer(new int[]{newDist , nbr});
                    dist[nbr] = newDist;
                }
            }
        }
        int max = 0;
        for(int i=1;i<=n;i++)
        {
            int d = dist[i];
            //System.out.print(d+" ");
            if(d == Integer.MAX_VALUE) return -1;
            max = Math.max(max , d);

        }
        return max;
    }
}