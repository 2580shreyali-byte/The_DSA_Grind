class Solution {
    public long subArrayRanges(int[] nums) {
        long ans=0;
        for(int i=0;i<nums.length;i++){
            long mx=Long.MIN_VALUE;
            long mn=Long.MAX_VALUE;
            for(int j=i;j<nums.length;j++){
                mx=Math.max(mx,nums[j]);
                mn=Math.min(mn,nums[j]);
                ans+=Math.abs(mx-mn);
            }
        }
        return ans;
    }
}