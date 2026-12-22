public class Variables {
    public static void main(String[] args) {

        // A pharmacy shelf: name, price and quantity of one item.
        String drugName = "Panadol";
        double price = 25.5;
        int quantity = 40;

        System.out.println("Drug: " + drugName);
        System.out.println("Price: " + price);
        System.out.println("Quantity on the shelf: " + quantity);

        // Change the quantity after selling some boxes.
        quantity = quantity - 5;
        System.out.println("Quantity after selling 5: " + quantity);
    }
}
