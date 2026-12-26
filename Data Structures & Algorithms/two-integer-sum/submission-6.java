class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int result = target - nums[i];

            if (seen.containsKey(nums[i])) {
                return new int[] {seen.get(nums[i]), i};
            }

            seen.put(result, i);
        }

        return new int[0];
    }
}
