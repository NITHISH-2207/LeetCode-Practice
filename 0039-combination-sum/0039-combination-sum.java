class Solution {
    List<List<Integer>>res=new ArrayList<>();
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        backtrack(0,target,candidates,new ArrayList<>());
        return res;
    }
    public void backtrack(int index,int target,int[] candidates,List<Integer>al){
        if(target==0){
            res.add(new ArrayList<>(al));
            return;
        }
        if(target<0){
            return;
        }
        for(int i=index;i<candidates.length;i++){
            al.add(candidates[i]);
            backtrack(i,target-candidates[i],candidates,al);
            al.remove(al.size()-1);
        }
    }
}