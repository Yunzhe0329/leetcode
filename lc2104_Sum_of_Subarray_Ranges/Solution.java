package lc2104_Sum_of_Subarray_Ranges;

// LeetCode 2104. Sum of Subarray Ranges
class Solution {
    public long subArrayRanges(int[] nums) {
        long result = 0;
        for (int l = 0; l < nums.length; l++) {
            int high = nums[l];
            int low = nums[l];
            for (int r = l + 1; r < nums.length; r++) {
                high = Math.max(high, nums[r]);
                low = Math.min(low, nums[r]);
                result += (long) high - low;
            }
        }
        return result;
    }
}
