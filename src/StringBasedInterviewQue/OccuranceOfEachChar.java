package StringBasedInterviewQue;

import java.util.HashMap;
import java.util.Map;

public class OccuranceOfEachChar {
    public static void main(String[] args) {
        String s = "Automation";
        Occurance(s);
    }

    public static void Occurance(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + ":" + entry.getValue());
        }
    }
}
