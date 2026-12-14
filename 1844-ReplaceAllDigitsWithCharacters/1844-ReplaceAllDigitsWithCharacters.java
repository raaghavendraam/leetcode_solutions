// Last updated: 15/12/2026, 00:00:14
class Solution {
    public String replaceDigits(String s) {
        int num = 0;
        StringBuilder ans = new StringBuilder("");
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if(i%2==0) {
                ans.append(ch);
                num = (int)(ch);
            }
            else ans.append((char)(num+(((int)(ch))-48)));
        }
        return ans.toString();
    }
}