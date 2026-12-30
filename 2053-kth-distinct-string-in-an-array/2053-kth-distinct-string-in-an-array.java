class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer> map=new LinkedHashMap<>();
        for(int i=0;i<arr.length;i++){
            map.merge(arr[i],1,Integer::sum);
        }

        int count=0;
        for(var i:map.entrySet()){
            if(i.getValue() == 1){
                count++;
            }
            if(count == k){
                return i.getKey();
            }
        }

        return "";
    }
}