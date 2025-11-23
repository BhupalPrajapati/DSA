package Java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


// Q) Write a program in stream to get Employee names whose age is greater than 25


class Employee {
    private String name;
    public int age;

    public Employee(String name, int age) {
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

public class EmployeeAgeGreaterThan25 {
    public static void main(String[] args) {
        List<Employee> emp = Arrays.asList(
                new Employee("RAM", 24),
                new Employee("Shayam", 27),
                new Employee("Sita", 25),
                new Employee("Gita", 28));

        List<String> collect = emp.stream().filter(e -> e.getAge() > 25).map(Employee::getName).collect(Collectors.toList());
        System.out.println(collect);

    }


}
