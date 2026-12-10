class Solution {
    // Brute force: O(n^2) time, O(1) extra space.
    public int missingNumberBruteForce(int[] nums) {
        int n = nums.length;
        for (int candidate = 0; candidate <= n; candidate++) {
            boolean found = false;
            for (int num : nums) {
                if (num == candidate) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                return candidate;
            }
        }
        return -1;
    }

    // Better using extra space: O(n) time, O(n) extra space.
    public int missingNumberUsingExtraSpace(int[] nums) {
        int n = nums.length;
        boolean[] present = new boolean[n + 1];
        for (int num : nums) {
            present[num] = true;
        }
        for (int candidate = 0; candidate <= n; candidate++) {
            if (!present[candidate]) {
                return candidate;
            }
        }
        return -1;
    }

    // Optimal using the sum formula: O(n) time, O(1) extra space.
    public int missingNumber(int[] nums) {
        long n = nums.length;
        long expectedSum = n * (n + 1) / 2;
        long actualSum = 0;
        for (int num : nums) {
            actualSum += num;
        }
        return (int) (expectedSum - actualSum);
    }
}
