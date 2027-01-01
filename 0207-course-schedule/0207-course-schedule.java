class Solution {
    public boolean canFinish(int numCourses, int[][] pre) {
        int n = pre.length;
        int[] indegree = new int[numCourses];
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0;i<numCourses;i++) adj.add(new ArrayList<>());
        for(int[] arr : pre)
        {
            indegree[arr[0]]++;
            adj.get(arr[1]).add(arr[0]);
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<numCourses;i++){
            if(indegree[i] == 0) q.offer(i);
        }
        int idx = 0;
        while(!q.isEmpty())
        {
            int node = q.poll();
            idx++;
            for(int nbr : adj.get(node))
            {
                indegree[nbr]--;
                if(indegree[nbr] == 0) q.offer(nbr);
            }
        }
        return idx == numCourses;

    }
}