package Java8;

import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MoreThan10QuAns {
    public static void main(String[] args) {
        String s = "ABAC";
        Set<Character> collect = s.chars().mapToObj(c -> (char) c).
                collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).
                entrySet().stream().filter(e -> e.getValue() > 1).map(Map.Entry::getKey)
                .collect(Collectors.toSet());
        System.out.println(collect);

        char[] st = {'A','D','C','B'};
        Arrays.sort(st);

        System.out.println(st);

    }
}
