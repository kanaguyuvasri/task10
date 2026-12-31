import java.util.Scanner;
class Employee {
    int empId;
    String empName;
    double basicSalary;
    double bonus;
    void acceptDetails(int id, String name, double salary, double b) {
        empId = id;
        empName = name;
        basicSalary = salary;
        bonus = b;
    }
    double calculateSalary() {
        return basicSalary + bonus;
    }
    void displayDetails() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Basic Salary: " + (int)basicSalary);
        System.out.println("Bonus: " + (int)bonus);
        System.out.println("Total Salary: " + (int)calculateSalary());
    }
}
public class Task11EmployeeSalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Employee e = new Employee();
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Basic Salary: ");
        double salary = sc.nextDouble();
        System.out.print("Enter Bonus: ");
        double bonus = sc.nextDouble();
        e.acceptDetails(id, name, salary, bonus);
        e.displayDetails();
        sc.close();
    }
}
