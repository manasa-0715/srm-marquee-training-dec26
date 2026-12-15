class Solution {
    private static final int MOD = 1000000007;

    public int countFriendsPairings(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }

        int previousTwo = 1;
        int previousOne = 1;

        for (int i = 2; i <= n; i++) {
            int current = (previousOne + (int) ((long) (i - 1) * previousTwo % MOD)) % MOD;
            previousTwo = previousOne;
            previousOne = current;
        }

        return previousOne;
    }
}
