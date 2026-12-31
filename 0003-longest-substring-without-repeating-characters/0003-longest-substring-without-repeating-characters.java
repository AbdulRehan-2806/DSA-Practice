class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n  = s.length();
        Map<Character,Integer> hm = new HashMap<>();
        int max = 0;
        int left = 0;
        for(int right = 0 ; right < n ; right ++)
        {
            char c = s.charAt(right);
            if(hm.containsKey(c) && hm.get(c) >= left)
            {
                left = hm.get(c) + 1;
            }
            max = Math.max(max , right-left+1);
            hm.put(c , right);
        }
        return max;
    }
}