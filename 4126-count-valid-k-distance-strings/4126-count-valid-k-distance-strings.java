class Solution {
    public int countValidStrings(int n, int k) {
        int mod = (int)1e9+7;
        long ans = 1;
        int i=1;
        while(i<=n && i<=k){
            ans = (ans*26)%mod;
            i++;
        }
        while(i<=n)
        {
            ans = (ans*25)%mod;
            i++;
        }
        return (int)ans;
    }
}