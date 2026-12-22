public class IfElseStockCheck {
    public static void main(String[] args) {

        int quantity = 8;

        // If the quantity is small, the pharmacy has to reorder.
        if (quantity == 0) {
            System.out.println("Out of stock, order it today.");
        } else if (quantity < 10) {
            System.out.println("Low stock, add it to the order list.");
        } else {
            System.out.println("Stock is fine.");
        }

        // Try it with other values: 0, 8, 40.
    }
}
