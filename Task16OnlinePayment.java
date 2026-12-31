
import java.util.Scanner;

class Payment {

    void processPayment(double amount) {
        System.out.println("Transaction Amount: " + amount);
    }
}

class UPIPayment extends Payment {

    @Override
    void processPayment(double amount) {
        double charge = amount * 0.01;
        double finalAmount = amount + charge;

        System.out.println("Payment Method: UPI");
        System.out.println("Transaction Amount: " + amount);
        System.out.println("Additional Charge: " + charge);
        System.out.println("Final Amount: " + finalAmount);
    }
}

class CardPayment extends Payment {

    @Override
    void processPayment(double amount) {
        double charge = amount * 0.02;
        double finalAmount = amount + charge;

        System.out.println("Payment Method: CARD");
        System.out.println("Transaction Amount: " + amount);
        System.out.println("Additional Charge: " + charge);
        System.out.println("Final Amount: " + finalAmount);
    }
}

public class Task16OnlinePayment  {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Payment Type (UPI/CARD): ");
        String type = sc.nextLine();

        System.out.print("Enter Transaction Amount: ");
        double amount = sc.nextDouble();

        Payment p;

        if (type.equalsIgnoreCase("UPI")) {
            p = new UPIPayment();
        } 
        else if (type.equalsIgnoreCase("CARD")) {
            p = new CardPayment();
        } 
        else {
            System.out.println("Invalid Payment Type");
            sc.close();
            return;
        }

        p.processPayment(amount);

        sc.close();
    }
}
