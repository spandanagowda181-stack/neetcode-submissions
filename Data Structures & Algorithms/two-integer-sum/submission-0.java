class Solution {
    public int[] twoSum(int[] nums, int target) {

        HashMap<Integer, Integer> data = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            int n = nums[i];

            if (data.containsKey(target - n)) {
                return new int[] { data.get(target - n), i };
            }

            data.put(n, i);
        }

        return new int[] {};
    }
}