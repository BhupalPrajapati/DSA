package StringBasedInterviewQue;

public class ReverseWordInPlace {
    public static void main(String[] args) {
        String input = "I Love You";
        String output = reverse(input);
        System.out.println(output); // Output: "I evoL uoY"
    }

    public static String reverse(String input) {
        String[] words = input.split(" ");
        StringBuilder result = new StringBuilder();

        for (String word : words) {
            StringBuilder reversed = new StringBuilder(word).reverse();
            result.append(reversed).append(" ");
        }

        return result.toString().trim();
    }
}
