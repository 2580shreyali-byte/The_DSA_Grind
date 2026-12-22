class Solution {
    public int minDeletion(String s, int k) {
        HashMap <Character,Integer> map=new HashMap<>();
        int freq[]=new int[26];
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
            freq[ch-'a']++;
        }
        if(map.size()<=k){
            return 0;
        }
        Arrays.sort(freq);
        int e=0,ans=0;
        for(int i=25;i>=0;i--){
            if(e>=k){
                ans+=freq[i];
            }
            else{
                e++;
            }
        }
        return ans;
    }
}