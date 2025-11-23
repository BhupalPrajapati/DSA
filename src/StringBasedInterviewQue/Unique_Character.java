package StringBasedInterviewQue;

import java.util.HashMap;
import java.util.Map;

public class Unique_Character {
    public static void main(String[] args) {
        String s = "AABBCCDDE";  //output: E
        Unique(s);

    }

    public static void Unique(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1) {
                System.out.println(entry.getKey());
            }
        }
    }

}
