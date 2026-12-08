class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long sum = 0;
        long min = Integer.MAX_VALUE;
        int minidx = n;
        for(int num : nums) sum += (long)num;
        long ps = 0;
        for(int i=0;i<n;i++)
        {
            ps += nums[i];
            long rem = sum - ps;
            long diff;
            if(i == n-1) diff = ps/(i+1);
            else diff = Math.abs(ps/(i+1) - rem/(n-i-1));
            if(diff < min){
                min = diff;
                minidx = i;
            }
        }
        return minidx;
    }
}