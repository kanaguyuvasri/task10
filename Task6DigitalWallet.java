import java.util.Scanner;
public class Task6DigitalWallet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number of Transactions: ");
        int n = sc.nextInt();
        int deposit = 0;
        int withdraw = 0;
        System.out.println("Enter Transaction Amounts:");
        for (int i = 1; i <= n; i++) {
            int amount = sc.nextInt();
            if (amount > 0) {
                deposit = deposit + amount;
            }
            else {
                withdraw = withdraw + Math.abs(amount);
            }
        }
        int net = deposit - withdraw;
        System.out.println("Total Deposits: " + deposit);
        System.out.println("Total Withdrawals: " + withdraw);
        System.out.println("Net Amount: " + net);
        sc.close();
    }
}
