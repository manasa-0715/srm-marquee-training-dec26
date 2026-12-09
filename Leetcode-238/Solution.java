class Solution {
    // Prefix/suffix approach: O(n) time and O(1) extra space, excluding the output array.
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] output = new int[n];
        int suffix = 1;

        for (int i = n - 1; i >= 0; i--) {
            output[i] = suffix;
            suffix *= nums[i];
        }

        int prefix = 1;
        for (int i = 0; i < n; i++) {
            output[i] *= prefix;
            prefix *= nums[i];
        }

        return output;
    }

    // Brute-force approach: O(n^2) time.
    public int[] productExceptSelfBruteForce(int[] nums) {
        int[] result = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            int product = 1;
            for (int j = 0; j < nums.length; j++) {
                if (i != j) {
                    product *= nums[j];
                }
            }
            result[i] = product;
        }
        return result;
    }
}
