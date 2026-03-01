import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.*;


public class EmployeeManagementStream {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		List<Employee> employees = new ArrayList<>();

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        for (int i = 1; i <= n; i++) {
            System.out.println("\nEnter details for Employee " + i);

            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();
            sc.nextLine();

            employees.add(new Employee(id, name, department, salary));
        }

     // 1. All employees
        System.out.println("\nAll Employees:");
        if (employees.isEmpty()) {
            System.out.println("No employee records found.");
        } else {
            employees.forEach(System.out::println);
        }

        // 2. Salary > 50,000
        System.out.println("\nEmployees with Salary > 50,000:");
        List<Employee> highSalary = employees.stream()
                .filter(e -> e.getSalary() > 50000)
                .toList();
        if (highSalary.isEmpty()) {
            System.out.println("No employee having high salary.");
        } else {
            highSalary.forEach(System.out::println);
        }

        // 3.Sort by Salary
        System.out.println("\nEmployees Sorted By Salary:");
        if (employees.isEmpty()) {
            System.out.println("No employee records available to sort.");
        } else {
            employees.stream()
                    .sorted(Comparator.comparing(Employee::getSalary))
                    .forEach(System.out::println);
        }

        // 4.Group By Department
        System.out.println("\nGroup Employees By Department:");
        if (employees.isEmpty()) {
            System.out.println("No data to group.");
        } else {
            Map<String, List<Employee>> groupByDept = employees.stream()
                    .collect(Collectors.groupingBy(Employee::getDepartment));

            if (groupByDept.isEmpty()) {
                System.out.println("No department grouping available.");
            } else {
                groupByDept.forEach((dept, empList) ->
                        System.out.println(dept + " : " + empList));
            }
        }

        // 5.Highest Paid Employee
        System.out.println("\nHighest Paid Employee:");
        Optional<Employee> highest = employees.stream()
                .max(Comparator.comparing(Employee::getSalary));

        if (highest.isEmpty()) {
            System.out.println("No employee found.");
        } else {
            System.out.println(highest.get());
        }

        // 6.Average Salary By Department
        System.out.println("\nAverage Salary By Department:");
        if (employees.isEmpty()) {
            System.out.println("No employee data available.");
        } else {
            Map<String, Double> avgSalaryByDept = employees.stream()
                    .collect(Collectors.groupingBy(
                            Employee::getDepartment,
                            Collectors.averagingDouble(Employee::getSalary)
                    ));

            if (avgSalaryByDept.isEmpty()) {
                System.out.println("No salary data available.");
            } else {
                avgSalaryByDept.forEach((dept, avg) ->
                        System.out.println(dept + " → " + avg));
            }
        }
	}

}
