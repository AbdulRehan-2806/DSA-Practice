class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder("");
        for(int i=0;i<n;i++)
        {
            char c = s.charAt(i);
            if(i%2 == 0){
                sb.append(c);
                continue;
            }
            char prev = s.charAt(i-1);
            char res = (char)(prev+(c-'0'));
            sb.append(res);
        }
        return sb.toString();
    }
}