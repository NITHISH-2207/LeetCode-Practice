class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int r=cardPoints.length-1;
        int lsum=0;
        int rsum=0;
        int max=0;

        for(int i=0;i<k;i++){
            lsum+=cardPoints[i];
        }
        max=lsum;
        
        for(int i=k-1;i>=0;i--){
            lsum -= cardPoints[i];
            rsum += cardPoints[r--];
            max=Math.max(max,rsum+lsum);
        }

        return max;
        
        }
}