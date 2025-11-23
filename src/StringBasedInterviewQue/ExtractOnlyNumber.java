package StringBasedInterviewQue;

public class ExtractOnlyNumber {
    public static void main(String[] args) {
        String s = "String123$";
        String reg = s.replaceAll("[^0-9]"," ");
        System.out.println(reg);
    }
}
