class Solution {
    public int climbStairs(int n) {
        return helper(n);
    }

    public int helper(int n) {
        if (n <= 1) {
            return 1;
        }

        int ans = helper(n - 1) + helper(n - 2);
        return ans;
    }
}
