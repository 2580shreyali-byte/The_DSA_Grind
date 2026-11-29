class Solution {
    public String reversePrefix(String word, char ch) {
        int idx=0;
        for(int i=0;i<word.length();i++){
            char c=word.charAt(i);
            if(c==ch){
                idx=i;
                break;
            }
        }
        StringBuilder sb=new StringBuilder();
        for(int i=idx;i>=0;i--){
            sb.append(word.charAt(i));
        }
        for(int i=idx+1;i<word.length();i++){
            sb.append(word.charAt(i));
        }
        return sb.toString();
    }
}