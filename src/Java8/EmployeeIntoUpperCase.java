package Java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class EmployeeIntoUpperCase {
    public static void main(String[] args) {
        List<String> emp = Arrays.asList("ram", "shayam", "sita", "gita");
        List<String> collect = emp.stream().map(String::toUpperCase).collect(Collectors.toList());
        System.out.println(collect);
    }
}
