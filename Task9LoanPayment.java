
import java.util.Scanner;

public class Task9LoanPayment {

    public static int calculateTotal(int payment, int months) {

        if (months == 0) {
            return 0;
        }

        return payment + calculateTotal(payment, months - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Monthly Payment: ");
        int payment = sc.nextInt();

        System.out.print("Enter Number of Months: ");
        int months = sc.nextInt();

        int total = calculateTotal(payment, months);

        System.out.println("Total Payment: " + total);

        sc.close();
    }
}
