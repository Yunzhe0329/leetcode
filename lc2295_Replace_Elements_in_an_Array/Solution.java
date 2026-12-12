package lc2295_Replace_Elements_in_an_Array;

// LeetCode 2295. Replace Elements in an Array
import java.util.*;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> mp = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            mp.put(nums[i], i);
        }

        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];
            int idx = mp.get(oldVal);
            nums[idx] = newVal;
            mp.remove(oldVal);
            mp.put(newVal, idx);
        }
        return nums;
    }
}
