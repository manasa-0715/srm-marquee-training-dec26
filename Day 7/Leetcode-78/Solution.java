import java.util.ArrayList;
import java.util.List;

class Solution {
    public void backTrack(int index, int[] nums, List<List<Integer>> ans, List<Integer> ds) {
        ans.add(new ArrayList<>(ds));

        for (int i = index; i < nums.length; i++) {
            ds.add(nums[i]);
            backTrack(i + 1, nums, ans, ds);
            ds.remove(ds.size() - 1);
        }
    }

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        backTrack(0, nums, ans, new ArrayList<>());
        return ans;
    }
}