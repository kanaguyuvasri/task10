import java.util.Scanner;
class Student {
    private int rollNumber;
    private String studentName;
    private int marks;
    void setDetails(int roll, String name) {
        rollNumber = roll;
        studentName = name;
    }
    public void setMarks(int marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        }
        else {
            System.out.println("Invalid Marks");
        }
    }
    public int getMarks() {
        return marks;
    }
    public char calculateGrade() {
        if (marks >= 90) {
            return 'A';
        }
        else if (marks >= 75) {
            return 'B';
        }
        else if (marks >= 60) {
            return 'C';
        }
        else {
            return 'F';
        }
    }
    public void displayDetails() {
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Student Name: " + studentName);
        System.out.println("Marks: " + getMarks());
        if (calculateGrade() == 'F') {
            System.out.println("Grade: Fail");
        }
        else {
            System.out.println("Grade: " + calculateGrade());
        }
    }
}
public class Task13StudentResult {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student s = new Student();
        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();
        s.setDetails(roll, name);
        s.setMarks(marks);
        s.displayDetails();
        sc.close();
    }
}
