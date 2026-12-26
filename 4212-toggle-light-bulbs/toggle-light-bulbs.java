class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List <Integer> list=new ArrayList<>();
        boolean sw[]=new boolean[101];
        for(int i=0;i<bulbs.size();i++){
            sw[bulbs.get(i)]=!sw[bulbs.get(i)];
        }
        for(int i=0;i<sw.length;i++){
            if(sw[i]){
                list.add(i);
            }
        }
        return list;
    }
}