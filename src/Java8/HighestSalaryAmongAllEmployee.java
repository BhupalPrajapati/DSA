package Java8;

import java.util.*;

class Employee2 {
    private String name;
    private float salary;

    public Employee2(String name, float salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public float getSalary() {
        return salary;
    }
}

// Q) find the highest salary among all the employees
public class HighestSalaryAmongAllEmployee {
    public static void main(String[] args) {
        List<Employee2> emp = Arrays.asList(
                new Employee2("Ram", 30000.0f),
                new Employee2("Shayam", 24000.0f),
                new Employee2("Gita", 25500.3f),
                new Employee2("Sita", 28000.0f)
        );

        // this approach will print the highest salary only without employee name
        OptionalDouble max = emp.stream()
                .mapToDouble(Employee2::getSalary)
                .max();
        if (max.isPresent()) {
            System.out.println("Highest Salary: " + max.getAsDouble());
        } else {
            System.out.println("No Employee found");
        }

        // if you want to print the employee as well as then use the comparator
        Optional<Employee2> paid = emp.stream().max(Comparator.comparingDouble(Employee2::getSalary));
        paid.ifPresent(e -> System.out.println("height paid employee:" + e.getName() + "With salary: " + e.getSalary()));


        // find the 2nd highest salary

        Optional<Employee2> secondHeightSalary = emp.stream().sorted(Comparator.comparingDouble(Employee2::getSalary).reversed())  // sorted into reversed so the height salary will come front
                .distinct() // removing duplicate
                .skip(1)  //skipping 1st salary
                .findFirst();  // then pick 1st one
        secondHeightSalary.ifPresent(e -> System.out.println(e.getName() + ": "+ e.getSalary()));
    }
}
