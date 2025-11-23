package LeetCode;

public class Longest_Common_prefix {
    public static void main(String[] args) {
        String[] s = {"apple", "appl", "appe", "app"};
        System.out.println(LongestPrefix(s));
    }

    public static String LongestPrefix(String[] s) {
        if (s == null || s.length == 0) {
            return " ";
        }

        String prefix = s[0];  // apple
        for (int i = 1; i < s.length; i++) {
            while (s[i].indexOf(prefix) != 0) {
                prefix = prefix.substring(0, prefix.length() - 1);
                if (prefix.isEmpty()) {
                    return " ";
                }
            }
        }
        return prefix;
    }
}
