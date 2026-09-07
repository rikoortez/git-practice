import java.util.Scanner;

public class samplecode1 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String item;
        int qty;
        double price;
        double total;
        double cash;
        double change;

        System.out.print("Enter item: ");
        item = input.nextLine();

        System.out.print("Enter quantity: ");
        qty = input.nextInt();

        System.out.print("Enter price: ");
        price = input.nextDouble();

        total = qty * price;

        System.out.print("Enter cash payment: ");
        cash = input.nextDouble();

        change = cash - total;

        System.out.println("Item: " + item);
        System.out.println("Quantity: " + qty);
        System.out.println("Price: " + price);
        System.out.println("Total Payment: " + total);
        System.out.println("Change: " + change);

        input.close();
    }
}