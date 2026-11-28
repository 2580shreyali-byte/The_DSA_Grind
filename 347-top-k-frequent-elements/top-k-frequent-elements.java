class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Arrays.sort(nums);
        HashMap <Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        int c=0;
        int ans[]=new int[k];
        while(c<k){
            int max=Integer.MIN_VALUE;
            int val=0;
            for(int el:map.keySet()){
                if(map.get(el)>max){
                    max=map.get(el);
                    val=el;
                }
            }
            ans[c++]=val;
            map.remove(val);
        }
        return ans;
    }
}