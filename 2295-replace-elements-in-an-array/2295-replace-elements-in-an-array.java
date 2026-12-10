class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int m = operations.length;
        int[] arr = new int[n];
        Map<Integer,Integer> hm = new HashMap<>();
        for(int i=0;i<n;i++)
        {
            hm.put(nums[i] , i);
            arr[i] = nums[i];
        }
        for(int[] op : operations)
        {
            int ele = op[0];
            int replace = op[1];
            int idx = hm.get(ele);
            hm.remove(ele);
            arr[idx] = replace;
            hm.put(replace , idx);
            //System.out.println(ele+" "+replace+" "+idx+" "+arr[idx]);
        }
        return arr;
    }
}