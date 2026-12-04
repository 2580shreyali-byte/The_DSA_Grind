class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        HashMap <Integer,Integer> map=new HashMap<>();
        int arr[]=new int[2];
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        int i=0;
        for(int el:map.keySet()){
            if(map.get(el)==2){
                arr[i++]=el;
            }
        }
        return arr;
    }
}