package lc1844_Replace_All_Digits_with_Characters;

// LeetCode 1844. Replace All Digits with Characters
class Solution {
    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();
        for (int i = 1; i < chars.length; i += 2) {
            chars[i] = (char) ((chars[i] - '0') + chars[i - 1]);
        }
        return new String(chars);
    }
}
