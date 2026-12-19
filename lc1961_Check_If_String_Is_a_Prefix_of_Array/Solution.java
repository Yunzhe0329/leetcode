package lc1961_Check_If_String_Is_a_Prefix_of_Array;

// LeetCode 1961. Check If String Is a Prefix of Array
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int m = words.length;
        int i = 0;
        int j = 0;
        while (i < n && j < m) {
            for (int k = 0; k < words[j].length(); k++) {
                if (i >= n || s.charAt(i) != words[j].charAt(k)) {
                    return false;
                }
                i++;
            }
            j++;
        }
        return i == n;
    }
}
