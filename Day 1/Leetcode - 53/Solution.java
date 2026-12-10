class Solution {
    int[]dp;
    public int maxSubArray(int[] nums) {
        int max=nums[0];
        int sum=nums[0];
        for(int i=1;i<nums.length;i++){
            sum=Math.max(nums[i],sum+nums[i]);

            max=Math.max(max,sum);
    }
    return max;

        // int n=nums.length;
        // int ans=0;
        // for(int i =0;i < n ;i++){
        //     int sum=0;
        //     for(int j=i;j<n;j++){
        //         sum+=nums[j];
        //         ans =Math.max(ans,sum);
        //     }
            

        // }
        // return ans;

    

    }      
}
