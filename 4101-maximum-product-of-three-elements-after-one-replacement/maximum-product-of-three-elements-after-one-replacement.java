class Solution {
    public long maxProduct(int[] nums) {
        int min=Integer.MAX_VALUE;
        long prod=1;
        for(int i=0;i<nums.length;i++){
            if(Math.abs(nums[i])<Math.abs(min)){
                min=nums[i];
            }
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i]==min){
                nums[i]=100000;
                break;
            }
        }
        Arrays.sort(nums);
        int l=0,r=nums.length-1,c=0;
        while(c<3){
            if(Math.abs(nums[l])<=Math.abs(nums[r])){
                prod*=nums[r];
                r--;
            }
            else{
                prod*=nums[l];
                l++;
            }
            c++;
        }
        return Math.abs(prod);
    }
}