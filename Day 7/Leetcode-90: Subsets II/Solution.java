import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public void subSets(int ind, int[] nums, List<List<Integer>> ans, List<Integer> ds) {
        ans.add(new ArrayList<>(ds));
        for (int i = ind; i < nums.length; i++) {
            if (i > ind && nums[i] == nums[i - 1]) {
                continue;
            }
            ds.add(nums[i]);
            subSets(i + 1, nums, ans, ds);
            ds.remove(ds.size() - 1);
        }
    }

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);
        subSets(0, nums, ans, new ArrayList<>());
        return ans;
    }
}
