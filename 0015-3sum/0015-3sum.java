class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        List<List<Integer>> ans = new ArrayList<>();
        Set<List<Integer>> hs = new HashSet<>();
        int i = 0;
        while(i<n)
        {
            int j = i+1 , k = n-1;
            while(j<k)
            {
                int sum = nums[i]+nums[j]+nums[k];
                if(sum < 0) j++;
                else if(sum > 0) k--;
                else{
                    List<Integer> al = new ArrayList<>(List.of(nums[i],nums[j],nums[k]));
                    if(!hs.contains(al)) ans.add(al);
                    hs.add(al);
                    j++;
                    k--;
                }
            }
            i++;
        }
        return ans;
    }
}