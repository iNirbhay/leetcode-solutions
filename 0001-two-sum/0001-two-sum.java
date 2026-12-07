class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] ans = new int[nums.length];
        for(int i = 0; i < nums.length; i++) {
            for(int j = 1 + i; j < nums.length; j++) {
                if(nums[i] + nums[j] == target) {
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{};
    }
}