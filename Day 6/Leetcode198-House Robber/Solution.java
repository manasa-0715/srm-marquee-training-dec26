public int rob(int[] nums){
        return helper(nums,0);

        

    }
    public int helper(int[] nums,int ind){
        if(ind>=nums.length){
            return 0;
        }
        int take=nums[ind]+helper(nums,ind+2);
        int nonTake=helper(nums,ind+1);
        return Math.max(take,nonTake);
        
    }
