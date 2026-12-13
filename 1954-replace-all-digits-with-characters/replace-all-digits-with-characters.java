class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(i%2!=0){
                char ch1=s.charAt(i-1);
                sb.append((char)(ch+ch1-'0'));
            }
            else{
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}