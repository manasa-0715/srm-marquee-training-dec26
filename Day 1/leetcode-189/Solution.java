class Solution {
    // Reverse-based approach: O(n) time and O(1) extra space.
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        if (n == 0) {
            return;
        }

        k %= n;
        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }

    private void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }

    // Brute-force approach: O(n * k) time and O(1) extra space.
    public void rotateBruteForce(int[] nums, int k) {
        int n = nums.length;
        if (n == 0) {
            return;
        }

        k %= n;
        for (int r = 0; r < k; r++) {
            int last = nums[n - 1];
            for (int i = n - 1; i > 0; i--) {
                nums[i] = nums[i - 1];
            }
            nums[0] = last;
        }
    }
}
