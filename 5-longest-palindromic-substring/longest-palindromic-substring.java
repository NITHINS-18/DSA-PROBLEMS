class Solution {
    int maxStart = 0;
    int maxLen = 0;
    public String longestPalindrome(String s) {
        if (s == null || s.isEmpty()) return "";
        for (int i = 0; i < s.length(); i++) {
            checkPalindrome(s, i, i);
            checkPalindrome(s, i, i + 1);
        }
        return s.substring(maxStart, maxStart + maxLen);
    }
    void checkPalindrome(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        int currentLen = right - left - 1;
        if (currentLen > maxLen) {
            maxStart = left + 1;
            maxLen = currentLen;
        }
    }
}