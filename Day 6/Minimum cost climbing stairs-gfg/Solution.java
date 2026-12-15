class Solution {
    static int minCostClimbingStairs(int[] cost) {
        // Write your code here
        int start0=helper(cost,0,0);
        int start1=helper(cost,1,0);
        
        
       return Math.min(start0,start1);
        
        
        
    }
    public static  int helper(int[] cost,int ind,int minCost){
        if(ind>=cost.length)return minCost;
        int one=helper(cost,ind+1,minCost+cost[ind]);
        int ans =0;
        int two=helper(cost,ind+2,minCost+cost[ind]);
        ans=Math.min(one,two);
        return ans;
        
        
        
        
    }
};
