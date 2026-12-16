class Solution {
    public int coinChange(int[] coins, int amount) {
        return helper(coins, amount, 0);
    }

    public int helper(int[] coins, int amount, int i) {
        if (amount == 0) {
            return 0;
        }
        if (amount < 0 || i == coins.length) {
            return -1;
        }

        int nonTake = helper(coins, amount, i + 1);
        int take = helper(coins, amount - coins[i], i);

        if (take != -1) {
            take++;
        }
        if (nonTake == -1) {
            return take;
        }
        if (take == -1) {
            return nonTake;
        }
        return Math.min(nonTake, take);
    }
}
