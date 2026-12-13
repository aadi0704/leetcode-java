class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);
        for (int i =1;i<s.length();i+=2) {
            int shift = s.charAt(i)-'0';
            char ch = (char)(s.charAt(i-1)+shift);
            sb.setCharAt(i, ch);
        }
        return sb.toString();
    }
}