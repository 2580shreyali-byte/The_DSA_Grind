class Solution {
    public String longestPalindrome(String s) {
        int left=0;
        int maxlen=0;
        String ans="";
        while(left<s.length()){
            for(int right=left;right<s.length();right++){
                if(isPalindrome(s,left,right)){
                    int len=right-left+1;
                    if(len>maxlen){
                        maxlen=len;
                        ans=PalString(s,left,right);
                    }
                }
            }
            left++;
        }
        return ans;
    }
    public boolean isPalindrome(String s,int l,int r){
        while(l<=r){
            if(s.charAt(l)!=s.charAt(r)){
                return false;
            }
            else{
                l++;
                r--;
            }
        }
        return true;
    }
    public String PalString(String s,int l,int r){
        StringBuilder sb=new StringBuilder();
        for(int i=l;i<=r;i++){
            sb.append(s.charAt(i));
        }
        return sb.toString();
    }
}