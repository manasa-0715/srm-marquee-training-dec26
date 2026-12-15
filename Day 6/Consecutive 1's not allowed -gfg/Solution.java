class Solution {
    int countStrings(int n) {
        
       return helper(n);
        
    }
    public int helper(int n){
        int ans=0;
        if(n==1)return 2;
        if(n==0)return 1;
        int one= helper(n-1);
        int two = helper(n-2);
        ans=one+two;
        return ans ;
    }
}