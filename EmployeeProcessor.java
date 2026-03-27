import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Employee class representing an employee in a company
 */
class Employee {
    private String name;
    private int age;
    private String department;
    private double salary;

    // Constructor
    public Employee(String name, int age, String department, double salary) {
        this.name = name;
        this.age = age;
        this.department = department;
        this.salary = salary;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return name + " | " + age + " | " + department + " | " + salary;
    }
}

public class EmployeeProcessor {

    public static void main(String[] args) {
        // Step 1: Create dataset of employees
        List<Employee> employees = Arrays.asList(
                new Employee("Alice", 28, "Engineering", 80000),
                new Employee("Bob", 35, "Marketing", 65000),
                new Employee("Charlie", 40, "HR", 60000),
                new Employee("Diana", 30, "Engineering", 90000),
                new Employee("Ethan", 45, "Finance", 95000)
        );

        // Step 2: Function interface to get name and department concatenated
        Function<Employee, String> nameAndDept = emp -> emp.getName() + " - " + emp.getDepartment();

        // Step 3: Generate new collection with concatenated strings using streams
        List<String> nameDeptList = employees.stream()
                .map(nameAndDept) // apply function
                .collect(Collectors.toList());

        System.out.println("Employee Name and Department:");
        nameDeptList.forEach(System.out::println);

        // Step 4: Calculate average salary using streams
        double averageSalary = employees.stream()
                .mapToDouble(Employee::getSalary) // convert to double stream
                .average()
                .orElse(0.0); // default if empty

        System.out.println("\nAverage Salary of All Employees: " + averageSalary);

        // Step 5: Filter employees above a certain age threshold (e.g., 30)
        int ageThreshold = 30;
        List<Employee> filteredEmployees = employees.stream()
                .filter(emp -> emp.getAge() > ageThreshold)
                .collect(Collectors.toList());

        System.out.println("\nEmployees older than " + ageThreshold + " years:");
        filteredEmployees.forEach(System.out::println);
    }
}