class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> res=new ArrayList<>();
        for(int num:bulbs){
            if(res.contains(num)){
                res.remove(Integer.valueOf(num));
                continue;
            }
            res.add(num);
        }
        Collections.sort(res);
        return res;
    }
}