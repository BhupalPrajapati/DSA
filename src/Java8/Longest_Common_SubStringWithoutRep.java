package Java8;

import java.util.HashSet;
import java.util.Set;

public class Longest_Common_SubStringWithoutRep {

    public static void main(String[] args) {
        String s = "abcabcbb";
        System.out.println(Longest(s));

    }

    public static int Longest(String str) {
        int n = str.length();  // n = 8
        int left = 0;
        int right = 0;
        int max = 0;
        Set<Character> set = new HashSet<>();
        while (right < n) {
            if (!set.contains(str.charAt(right))) {
                set.add(str.charAt(right));
                max = Math.max(max, right - left + 1);
                right++;
            } else {
                set.remove(str.charAt(left));
                left++;
            }
        }
        return max;
    }
}
