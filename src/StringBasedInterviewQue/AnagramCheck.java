package StringBasedInterviewQue;

import java.util.Arrays;

public class AnagramCheck {
    public static void main(String[] args) {
        String s1 = "race";
        String s2 = "care";
        System.out.println(Anagram(s1, s2));
    }

    public static boolean Anagram(String s1, String s2) {
        if (s1.length() != s2.length())
            return false;

        char[] str1 = s1.toCharArray();
        char[] str2 = s2.toCharArray();

        Arrays.sort(str1);
        Arrays.sort(str2);

        return Arrays.equals(str1, str2);
    }


}
