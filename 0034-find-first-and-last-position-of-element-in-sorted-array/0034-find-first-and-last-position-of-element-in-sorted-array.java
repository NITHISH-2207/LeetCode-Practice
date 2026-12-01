class Solution {
    public int[] searchRange(int[] nums, int target) {
       
        // while(i<=j){
        //     if(nums[i] == target){
        //         arr[0]=i;
        //         break;
        //     }
        //     i++;
        // }

        // int l=0,r=nums.length-1;
        // while(l<=r){
        //     if(nums[r] == target){
        //         arr[1]=r;
        //         break;
        //     }
        //     r--;
        // }
        // return arr;

        int i=0,j=nums.length-1;
        int ans[]={-1,-1};
        while(i<=j){
            int m=i + (j-i)/2;
            if(nums[m] == target) {
                ans[0]=m;
                j=m-1;
            }
            else if(nums[m] < target){
                i=m+1;
            }
            else{
                j=m-1;
            }
        }

        int l=0,r=nums.length-1;
        while(l<=r){
            int m=l + (r-l)/2;
            if(nums[m]==target){
                ans[1]=m;
                l=m+1;
            }
            else if(nums[m] < target){
                l=m+1;
            }
            else{
                r=m-1;
            }
        }
        return ans;
    }
}