class Solution {
    public int countFriendsPairings(int n) {

        return helper(n);
    }

    public int helper(int n){
        if(n==2)return 2;
        if(n==1)return 1;
        if(n==0)return 0;

        int ans = helper(n-1)+(n-1) * helper(n-2);
        return ans;
    }
}
