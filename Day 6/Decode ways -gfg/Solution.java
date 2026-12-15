class Solution {
    public int countWays(String s) {
        return helper(s, 0);
    }

    public int helper(String s, int ind) {
        if (ind == s.length()) return 1;
        if (s.charAt(ind) - '0' == 0) return 0;

        int ans = helper(s, ind + 1);
        if (ind + 1 < s.length()) {
            int two = Integer.parseInt(s.substring(ind, ind + 2));
            if (two >= 10 && two <= 26) {
                ans += helper(s, ind + 2);
            }
        }
        return ans;
    }
}
