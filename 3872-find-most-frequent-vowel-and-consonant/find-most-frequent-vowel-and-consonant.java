class Solution {
    public int maxFreqSum(String s) {
        int freq[]=new int[26];
        int maxv=0,maxc=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='a'||ch=='e'|| ch=='i' ||ch=='o'||ch=='u'){
                freq[ch-'a']++;
                maxv=Math.max(maxv,freq[ch-'a']);
            }
            else{
                freq[ch-'a']++;
                maxc=Math.max(maxc,freq[ch-'a']);
            }
        }
        return maxv+maxc;
    }
}