class Solution {
    public int numberOfWays(int n) {
        return helper(0, n);
    }

    public int helper(int i, int n) {
        if (i == n) return 1;
        if (i > n) return 0;

        int vertical = helper(i + 1, n);
        int horizontal = helper(i + 2, n);
        return vertical + horizontal;
    }
}
