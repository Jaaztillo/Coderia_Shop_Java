// import arraylist
import java.util.ArrayList;

import items.item;

public class inventory {
    // Initialize an ArrayList for the inventory of the client
    private static final ArrayList<item> inventory = new ArrayList<item>();

    /**
     * add_item() method
     * add the item to the clients inventory
     * @param item
     */
    public static void add_item(item item) {
        inventory.add(item);
    }

    /**
     * remove_item() method
     * remote the item from the clients inventory
     * @param item
     */
    public static void remove_item(item item) {
        inventory.remove(item);
    }

    /**
     * display() method
     * display the current inventory of the client
     */
    public static void display () {
        System.out.println("\n--- inventory ---");

        // display each item in the clients inventory
        for (item item : inventory) {
            System.out.printf("- " + item.output() + "\n");
        }
    }
}
