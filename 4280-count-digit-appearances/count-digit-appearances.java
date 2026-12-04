class Solution {
    public int countDigitOccurrences(int[] nums, int digit) {
        int ans=0;
        for(int i=0;i<nums.length;i++){
            while(nums[i]!=0){
                int temp=nums[i]%10;
                if(temp==digit){
                    ans++;
                }
                nums[i]/=10;
            }
        }
        return ans;
    }
}