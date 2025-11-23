package LeetCode;

public class ScoreOfString {
    public static void main(String[] args) {
        String s = "hello";
        System.out.println(score(s));
    }

    public static int score(String s) {
        int n = s.length();
        int count = 0;
        for (int i = 1; i < n; i++) {
            int diff = s.charAt(i) - s.charAt(i - 1);
            count = (Math.abs(diff));
        }
        return count;
    }
}
