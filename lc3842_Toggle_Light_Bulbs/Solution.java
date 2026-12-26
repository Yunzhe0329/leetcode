package lc3842_Toggle_Light_Bulbs;

import java.util.*;

// LeetCode 3842. Toggle Light Bulbs

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] seen = new int[101];
        for (int bulb : bulbs) {
            seen[bulb]++;
        }
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < 101; i++) {
            if (seen[i] % 2 == 1) {
                result.add(i);
            }
        }
        return result;
    }
}
