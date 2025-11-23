package StringBasedInterviewQue;

public class CountOccuranceOfVowels {
    public static void main(String[] args) {
        String s = "Salenium Automation Testing";
        Count(s);
    }
    public static  void Count(String s){
        String v = s.replaceAll("[^aeiou]","");
        System.out.println(v);
    }
}
