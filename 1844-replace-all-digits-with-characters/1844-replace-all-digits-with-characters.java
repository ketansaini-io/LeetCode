class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb= new StringBuilder(s);
        for(int i=0;i<s.length();i+=2){
            if(i==s.length()-1&&(int)s.charAt(i)>=97)return sb.toString();
            shift(sb,i);
        }
        return sb.toString();
    }
    public void shift(StringBuilder sb ,int i){
        char p= (char)(sb.charAt(i)+(sb.charAt(i+1)-'0'));
        sb.setCharAt(i+1,p);
    }
}