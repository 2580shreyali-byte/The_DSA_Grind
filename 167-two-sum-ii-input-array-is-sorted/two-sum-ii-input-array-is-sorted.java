class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int l=0,r=numbers.length-1;
        while(l<r){
            int n=numbers[l]+numbers[r];
            if(n==target){
                return new int[]{l+1,r+1};
            }
            else if(n<target){
                l++;
            }
            else{
                r--;
            }
        }
        return new int[]{0,0};
    }
}