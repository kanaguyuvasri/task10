import java.util.Scanner;
class BankAccount {
    private int accountNumber;
    private String accountHolder;
    private double balance;
    void setDetails(int number, String name, double amount) {
        accountNumber = number;
        accountHolder = name;
        balance = amount;
    }
    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposit Successful");
        }
        else {
            System.out.println("Invalid Deposit Amount");
        }
    }
    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid Withdrawal Amount");
        }
        else if (amount > balance) {
            System.out.println("Insufficient Balance");
        }
        else {
            balance = balance - amount;
            System.out.println("Withdrawal Successful");
        }
    }
    double getBalance() {
        return balance;
    }
    void displayDetails() {
        System.out.println("Account Holder: " + accountHolder);
    }
}
public class Task12BankAccountSecurity {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount b = new BankAccount();
        System.out.print("Enter Account Number: ");
        int number = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();
        System.out.print("Enter Deposit Amount: ");
        double deposit = sc.nextDouble();
        System.out.print("Enter Withdrawal Amount: ");
        double withdraw = sc.nextDouble();
        b.setDetails(number, name, balance);
        b.displayDetails();
        b.deposit(deposit);
        b.withdraw(withdraw);
        System.out.println("Final Balance: " + (int)b.getBalance());
        sc.close();
    }
}
