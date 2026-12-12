package lc3561_Resulting_String_After_Adjacent_Removals;

// LeetCode 3561. Resulting String After Adjacent Removals
class Solution {
    public String resultingString(String s) {
        StringBuilder result = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (result.length() > 0) {
                char t = result.charAt(result.length() - 1);
                int distance = Math.abs(t - c);
                if (distance == 1 || distance == 25) {
                    result.deleteCharAt(result.length() - 1);
                    continue;
                }
            }
            result.append(c);
        }
        return result.toString();
    }
}
