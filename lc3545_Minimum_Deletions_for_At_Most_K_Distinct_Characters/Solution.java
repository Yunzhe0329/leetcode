package lc3545_Minimum_Deletions_for_At_Most_K_Distinct_Characters;

import java.util.*;

// LeetCode 3545. Minimum Deletions for At Most K Distinct Characters

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }
        Arrays.sort(freq);
        int result = 0;
        for (int i = 0; i < 26 - k; i++) {
            result += freq[i];
        }
        return result;
        // minimum deletion -> first delete the char with lowest frequency
        // minheap
        /*PriorityQueue<Integer> minheap = new PriorityQueue<>();
        for (int f : freq) {
            if (f > 0) {
                minheap.offer(f);
            }
        }
        int result = 0;
        while (minheap.size() > k) {
            result += minheap.poll();
        }
        return result;
        */
    }
}
