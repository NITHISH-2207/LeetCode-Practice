class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer,Integer> ans = new HashMap<>();
        List<Integer> res=new ArrayList<>();
        for(int i:bulbs){
            ans.merge(i,1,Integer::sum);
        }

        for(var i:ans.entrySet()){
            if(i.getValue()%2 != 0){
                res.add(i.getKey());
            }
        }

        Collections.sort(res);
        return res;


    }
}