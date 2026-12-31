import java.util.Scanner;
public class Task4EmployeePerformance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Subject 1 Score: ");
        int a = sc.nextInt();
        System.out.print("Enter Subject 2 Score: ");
        int b = sc.nextInt();
        System.out.print("Enter Subject 3 Score: ");
        int c = sc.nextInt();
        int total = a + b + c;
        double average = total / 3.0;
        char grade;
        if (a < 35 || b < 35 || c < 35) {
            grade = 'F';
        }
        else if (average >= 90) {
            grade = 'A';
        }
        else if (average >= 80) {
            grade = 'B';
        }
        else if (average >= 70) {
            grade = 'C';
        }
        else if (average >= 60) {
            grade = 'D';
        }
        else {
            grade = 'F';
        }
        System.out.println("Total: " + total);
        System.out.printf("Average: %.2f%n", average);
        if (grade == 'F') {
            System.out.println("Grade: Fail");
        }
        else {
            System.out.println("Grade: " + grade);
        }
        sc.close();
    }
}
