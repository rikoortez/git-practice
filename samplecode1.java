import java.util.Scanner;

public class samplecode1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String item;
        int quantity;
        double unitPrice;
        double totalPayment;
        double cashPayment;
        double change;

        System.out.print("Enter item: ");
        item = scanner.nextLine();

        System.out.print("Enter quantity: ");
        quantity = scanner.nextInt();

        System.out.print("Enter price: ");
        unitPrice = scanner.nextDouble();

        // Calculate the total payment for the item.
        totalPayment = quantity * unitPrice;

        System.out.print("Enter cash payment: ");
        cashPayment = scanner.nextDouble();

        // Calculate the change to be given.
        change = cashPayment - totalPayment;

        System.out.println("Item: " + item);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price: " + unitPrice);
        System.out.println("Total Payment: " + totalPayment);
        System.out.println("Change: " + change);

        scanner.close();
    }
}
