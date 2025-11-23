package Java8;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

// in this question we need to find the number which is start from the 1.
public class findAllNumberStartWith1 {
    public static void main(String[] args) {


       // List<Integer> list = List.of(10, 15, 8, 49, null); // list.of() method is not allowed null valuebcz it is support immutability
        List<Integer> list2 = Arrays.asList(10, 15, 8, 49, null);  // Arrays.asList() method allowed null bcz it is mutable support by the array

        //approach
        //1) remove the null from the list
        //2) we have a method in java 8 startWith("1"), so we will use this method

        List<Integer> collect = list2.stream().filter(Objects::nonNull)
                .filter(i -> i.toString().startsWith("1"))
                .collect(Collectors.toList());
        System.out.println(collect);
    }


}
