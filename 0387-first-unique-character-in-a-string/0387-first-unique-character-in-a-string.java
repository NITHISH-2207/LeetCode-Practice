class Solution {
    public int firstUniqChar(String s) {
        int len=s.length();
        for(int i=0;i<len;i++){
            int count=0;
            for(int j=0;j<len;j++){
                if(s.charAt(i) == s.charAt(j)  && i!=j){
                    count++;
                    break;
                }
            }

            if(count==0) return i;
        }
            return -1;
    }
}