package Java8;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;


public class collections {
    class P {
        P M1() {
            System.out.println("In P");
            return new P();
        }
    }

    class C extends P {
        P M1() throws NullPointerException {
            System.out.println("In C");
            return new C();
        }
    }

    public static void main(String[] args) {

        collections tt = new collections();
//            P obj1 = tt.new P();
//            obj1.M1(); // Output: In P
//
//            P obj2 = tt.new C();
//            obj2.M1(); // Output: In C


//        HashMap<String, String> data = new HashMap<String, String>();
//        String s1 = "sunil";
//        data.put(s1, "Sunil");
//        s1 = "suhas";
//
//
//
//        System.out.println(data.get("sunil"));
//        System.out.println(data.get(s1));


        // longest string in list of string

        List<String> list = List.of("Apple", "banana", "Rammmmmmmm");
        String s = list.stream().reduce((s1, s2) -> s1.length() > s2.length() ? s1 : s2).orElse("");
        System.out.println(s);


        //Calculate the average age of a list of Person objects using Java streams:

        class Person {

            String name;

            int age;

            public Person(String name, int age) {

                this.name = name;
                this.age = age;

            }

            public String getName() {
                return name;
            }

            public int getAge() {
                return age;
            }


        }

        List<Person> persons = Arrays.asList(new Person("Alice", 25),
                new Person("Bob", 30), new Person("Charlie", 35));


        double v = persons.stream().mapToInt(Person::getAge).average().orElse(0.0);
        System.out.println(v);


        //  Merge two sorted lists into a single sorted list using Java streams:
        List<Integer> l1 = List.of(11, 23, 44, 55, 23);
        List<Integer> l2 = List.of(11, 22, 33, 44);
        List<Integer> collect = Stream.concat(l1.stream(), l2.stream()).collect(Collectors.toList());
        System.out.println(collect);


        // find the intersection of the two list
        List<Integer> collect1 = l1.stream().filter(l2::contains).collect(Collectors.toList());
        System.out.println(collect1);


        // remove the duplicate element from the preserving order
        Set<Integer> collect2 = l1.stream().distinct().collect(Collectors.toSet());
        System.out.println(collect2);

        // start with j

        List<String> names = List.of("John", "Jane", "may");
        names.stream().filter(name -> name.startsWith("J")).forEach(System.out::println);


        // find the words whose length greater than 3

        List<Integer> lengths = names.stream().map(String::length).collect(Collectors.toList());
        System.out.println(lengths);
        names.parallelStream().filter(name -> name.length() > 3).forEach(System.out::println);


        //How do you join a list of strings with a custom delimiter, prefix, and suffix using Java
        List<String> st2 = Arrays.asList("Apple", "Banana", "Orange", "Grapes");
        String result = st2.stream().collect(Collectors.joining(",", "[", "]"));
        System.out.println(result);


        //Find the Sum of the First Two Elements in a List
        List<Integer> num = Arrays.asList(11, 12, 34, 55, 89);
        int sum = num.stream().limit(2).mapToInt(Integer::intValue).sum();
        System.out.println(sum);


        // find the occurance of word 'a' in the given string

        // 1st method

        String st = "vorce anaalytices";
        int ind = st.lastIndexOf('a');
        System.out.println(ind);

        // 2nd method

        int lastindex = -1;
        for (int i = 0; i < st.length(); i++) {
            if (st.charAt(i) == 'a' || st.charAt(i) == 'A') {
                lastindex = i;
            }
        }
        System.out.println(lastindex);


        // find the duplicate word in the given string
        String b = "aabc";
        HashMap<Character, Integer> mp = new HashMap<>();
        for (char c : b.toCharArray()) {
            mp.put(c, mp.getOrDefault(c, 0) + 1);
        }

        // 1st method
        for (char c : mp.keySet()) {
            System.out.println(c + ":" + mp.get(c));
        }

        //2nd method
        for (Map.Entry<Character, Integer> entry : mp.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + ": " + entry.getValue());
            }
        }


    }
}


