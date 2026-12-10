package algo;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

record Employee(int id, String name, String department, double salary) {}

public class EmployeeSorting {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee(1, "John", "IT", 60000),
                new Employee(2, "David", "HR", 45000),
                new Employee(3, "Smith", "IT", 75000),
                new Employee(4, "Mary", "Finance", 55000),
                new Employee(5, "Peter", "HR", 50000),
                new Employee(6, "Alex", "Finance", 65000)
        );


        Map<Integer, Employee> collect2 = employees.stream().collect(Collectors.toMap(Employee::id, Function.identity()));
        System.out.println(collect2);

        Map<Integer, String> collect3 = employees.stream().collect(Collectors.toMap(Employee::id, Employee::name));
        System.out.println(collect3);

        // Group employees by department using Stream

//        Map<String, List<String>> collect = employees.stream()
//                .collect(Collectors.groupingBy(Employee::department,
//                        Collectors.mapping(Employee::name, Collectors.toList())));

//        Double v = employees.stream().map(Employee::salary).distinct().sorted(Comparator.reverseOrder()).skip(1)
//                .findFirst().orElse(null);
//        System.out.println(v);


//        List<Employee> list = employees.stream().sorted(Comparator.comparing(Employee::name)
//                .thenComparing(Employee::salary)).toList();

        Map<String, Optional<Employee>> collect = employees.stream()
                .collect(Collectors.groupingBy(Employee::department,
                        Collectors.maxBy(Comparator.comparing(Employee::salary))));

        collect.forEach((dep , e) ->
                System.out.println(dep + "--" + e.orElse(null)));

        Map<String, Optional<Employee>> collect1 = employees.stream()
                .collect(Collectors.groupingBy(Employee::department,
                        Collectors.maxBy(Comparator.comparing(Employee::salary))));

        collect.forEach((d, e) -> {
            System.out.println(d + ".." + e.orElse(null));
        });
    }
}
