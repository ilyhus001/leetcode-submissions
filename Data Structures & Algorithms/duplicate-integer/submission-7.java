class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> hashset = new HashSet<Integer>();

        for (Integer num : nums) {
            if (hashset.contains(num)) return true;

            hashset.add(num);
        }
        return false;
    }
}