package Java8;

// Q) Write a program to group employee based on their department

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Employee1 {
    private String name;
    private String department;

    public Employee1(String name, String department) {
        this.name = name;
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String toString() {
        return name;
    }

}


public class GroupEmployeeBasedOnDept {
    public static void main(String[] args) {
        List<Employee1> list = Arrays.asList(
                new Employee1("Ram", "Physics"),
                new Employee1("Shayam", "Chemistry"),
                new Employee1("Gita", "Physics"),
                new Employee1("Sita", "Math"),
                new Employee1("Bhupal", "Chemistry")
        );

        Map<String, List<Employee1>> collect = list.stream().collect(Collectors.groupingBy(Employee1::getDepartment));
//        for (Map.Entry<String, List<Employee1>> entry : collect.entrySet()) {
//            System.out.println("Department:" + entry.getKey());
//            for (Employee1 employee1 : entry.getValue()) {
//                System.out.println("Employee: " + employee1);
//            }
//        }
        collect.forEach((dept, empList) ->
                System.out.println(dept + ":" + empList));
 
        // Count the employee on each department
        Map<String, Long> count = list.stream().collect(Collectors.groupingBy(Employee1::getDepartment, Collectors.counting()));

        count.forEach((dept, coun) -> System.out.println(dept + " : " + coun));
    }
}
