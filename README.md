# Employee Management using Java Streams

This project demonstrates how Java Stream API is used to process employee data in a functional and readable way.

1️⃣ Display All Employees

Uses forEach() to iterate through the list

Prints each employee using toString()

2️⃣ Filter Employees with Salary > 50,000

stream() converts the list into a stream

filter() applies a condition on salary

toList() collects matching employees into a new list

Original list remains unchanged

3️⃣ Sort Employees by Salary

sorted() arranges employees in ascending order

Comparator.comparing(Employee::getSalary) defines sorting logic

Sorting is applied only to the stream, not the original list

4️⃣ Group Employees by Department

groupingBy() groups employees based on department

Returns Map<String, List<Employee>>

Key → Department

Value → Employees in that department

5️⃣ Find Highest Paid Employee

max() finds employee with highest salary

Uses Comparator.comparing()

Returns Optional<Employee> to handle empty lists safely

6️⃣ Average Salary by Department

groupingBy() groups employees by department

averagingDouble() calculates average salary per department

Result stored as Map<String, Double>

# output look like this
<img width="862" height="646" alt="Screenshot 2026-03-01 200423" src="https://github.com/user-attachments/assets/ede0a608-7bea-4228-a00b-cc3bb761e4a3" />

<img width="1076" height="671" alt="Screenshot 2026-03-01 200441" src="https://github.com/user-attachments/assets/30931f35-f2d1-4edc-b0ca-d52b82ea86aa" />

