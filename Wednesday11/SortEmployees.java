package Wednesday11;

import java.util.*;

class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return name + " - " + salary;
    }
}

public class SortEmployees {

    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Rahul", 50000));
        employees.add(new Employee("Neha", 75000));
        employees.add(new Employee("Amit", 60000));
        employees.add(new Employee("Priya", 90000));

        // Sort by salary descending
        employees.sort((e1, e2) -> Double.compare(e2.salary, e1.salary));

        System.out.println("Employees sorted by salary (descending):");
        for (Employee e : employees) {
            System.out.println(e);
        }
    }
}
