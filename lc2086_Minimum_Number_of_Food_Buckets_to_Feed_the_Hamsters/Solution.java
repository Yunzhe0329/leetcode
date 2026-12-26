package lc2086_Minimum_Number_of_Food_Buckets_to_Feed_the_Hamsters;

// LeetCode 2086. Minimum Number of Food Buckets to Feed the Hamsters
class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int result = 0;
        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) != 'H') {
                continue;
            }
            if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                result++;
                i += 2;
            } else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                result++;
            } else {
                return -1;
            }
        }
        return result;
    }
}
