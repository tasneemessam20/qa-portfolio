public class DrugShelfLoop {
    public static void main(String[] args) {

        // A shelf of drugs, and a for loop that prints each one with its position.
        String[] shelf = {"Panadol", "Augmentin", "Brufen"};

        for (int i = 0; i < shelf.length; i++) {
            System.out.println(i + " - " + shelf[i]);
        }

        System.out.println("That is the whole shelf.");
    }
}
