class Solution {
    public int totalWaviness(int num1, int num2) {
        if(num2 <= 99){
            return 0;
        }
        int ans=0;
        for(int i=num1;i<=num2;i++){
            String s=""+i;
            for(int j=1;j<s.length()-1;j++){
                if(s.charAt(j)>s.charAt(j-1) && s.charAt(j)>s.charAt(j+1)){
                    ans++;
                }
                else if(s.charAt(j)<s.charAt(j-1) && s.charAt(j)<s.charAt(j+1)){
                    ans++;
                }
            }
        }
        return ans;
    }
}