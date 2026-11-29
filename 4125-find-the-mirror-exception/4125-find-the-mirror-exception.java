class Solution {
    public int findMirrorException(int[] nums) {
        int n = nums.length;
        Set<Integer> hs = new HashSet<>();
        for(int num : nums) hs.add(num);
        for(int num : hs)
        {
            int rev = reverse(num);
            if(!hs.contains(rev)) return num;
        }
        return -1;
    }
    public int reverse(int num)
    {
        int ans = 0;
        while(num>0)
        {
            ans = (ans*10)+(num%10);
            num /= 10;
        }
        return ans;
    }
}