class Solution {
    public String reversePrefix(String s, int k) {
        StringBuilder sb=new StringBuilder();
        int c=k;
        while(c!=0){
            sb.append(s.charAt(c-1));
            c--;
        }
        c=k;
        while(c!=s.length()){
            sb.append(s.charAt(c));
            c++;
        }
        return sb.toString();
    }
}