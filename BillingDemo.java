public class BillingDemo {
    public static void main(String[] args) {
        int qty = 4;
        double unitPrice = 12500.50;
        boolean isTaxable = true;
        String item = "Router";

        double total = qty * unitPrice;      // 50002.00
        if (isTaxable) {
            total = total * 1.18;            // 59002.36
        }
        System.out.printf("%s total: UGX %,.2f%n", item, total);
    }
}