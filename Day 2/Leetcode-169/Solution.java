class Solution {
    public int majorityElement(int[] nums) {
        
        #brute force  (space is compromised)
        int target = nums.length / 2;
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
            if (map.get(num) > target) {
                return num;
            }
        }
        return -1;


        #better (works only for n/2 case )
        Arrays.sort(nums);
        int n=nums.length;
        int mid=n/2;
        int candidate=nums[mid];
        return candidate;


        #optimal
        int candidate=0;
        int count=0;
        for(int num:nums){
            if(count==0){
                candidate=num;

            }
            if(num==candidate){
                count++;
            }
            else{
                count--;
            }

        }
        return candidate;

        

    }
}
