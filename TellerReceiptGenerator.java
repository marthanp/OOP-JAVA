import java.util.Scanner;

public class TellerReceiptGenerator {
    public static void main(String[] args) {
        final double VAT_RATE = 0.18;
        Scanner input = new Scanner(System.in);

        // (i) Read inputs
        System.out.print("Enter customer full name: ");
        String name = input.nextLine();
        System.out.print("Enter item description: ");
        String item = input.nextLine();
        System.out.print("Enter unit price (UGX): ");
        double unitPrice = input.nextDouble();
        System.out.print("Enter quantity: ");
        int qty = input.nextInt();

        // (ii) Calculations
        double subtotal = unitPrice * qty;
        double vat = subtotal * VAT_RATE;
        double grandTotal = subtotal + vat;

        // (iii) Formatted receipt
        System.out.println("\n====================================");
        System.out.println("\tKAMPALA FINTECH TELLER RECEIPT");
        System.out.println("====================================");
        System.out.printf("%-11s: %s%n", "Customer", name);
        System.out.printf("%-11s: %s%n", "Item", item);
        System.out.printf("%-11s: UGX %,12.2f%n", "Unit Price", unitPrice);
        System.out.printf("%-11s: %d%n", "Quantity", qty);
        System.out.println("------------------------------------");
        System.out.printf("%-12s UGX %,15.2f%n", "Subtotal", subtotal);
        System.out.printf("%-12s UGX %,15.2f%n", "VAT (18%)", vat);
        System.out.printf("%-12s UGX %,15.2f%n", "GRAND TOTAL", grandTotal);
        System.out.println("====================================");
        System.out.println("\tThank you for banking with us!\n");

        input.close();
    }
}