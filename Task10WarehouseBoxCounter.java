import java.util.Scanner;
public class Task10WarehouseBoxCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number of Racks: ");
        int n = sc.nextInt();
        int total = 0;
        for (int i = 1; i <= n; i++) {
            total = total + i;
        }
        System.out.println("Total Boxes: " + total);
        sc.close();
    }
}
