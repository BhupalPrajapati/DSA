package LeetCode;

public class LongestPalindrome {
    public static void main(String[] args) {
        String s = "babad";
        System.out.println(longP(s));
    }

    public static String longP(String s) {
        int start = 0, end = 0; // To track the bounds of the longest palindrome

        for (int i = 0; i < s.length(); i++) {
            int len1 = expandFromCenter(s, i, i);       // Odd-length palindrome
            int len2 = expandFromCenter(s, i, i + 1);   // Even-length palindrome

            int len = Math.max(len1, len2); // Maximum length of palindrome at index i

            if (len > end - start) {
                start = i - (len - 1) / 2; // Update the starting index
                end = i + len / 2;         // Update the ending index
            }
        }

        return s.substring(start, end + 1);
    }

    private static int expandFromCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;   // Expand to the left
            right++;  // Expand to the right
        }
        return right - left - 1; // Return the length of the palindrome
    }

}
