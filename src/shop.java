
// import array libraries
import java.util.ArrayList;
import java.util.Arrays;

// import scanner library
import java.util.Scanner;

import items.*;

public class shop {
    // Initialize shop_stock with objects
    private static final ArrayList<item> shop_stock = new ArrayList<item>(Arrays.asList(
        (item) new weapon("Sword", "(Weapon)", 100, 10),
        (item) new armor("Shield", "(Armor)", 150, 15),
        (item) new potion("Health Potion", "(Potion)", 50, 50)
    ));

    /**
     * display() method
     * Display the shop menu
     */
    public static void display () {
        System.out.println("\n--- Shop Items ---");

        // display each item in the shop_stock array
        for (item item : shop_stock) {
            String line;

            // show the index to the client and the output value for that item
            line = String.format("%d. %s\n",
                shop_stock.indexOf(item)+1, item.output()
            );

            System.out.printf(line);
        }
    }

    /**
     * store() method
     * Get the clients choice
     * buy the item
     * return the updated budget
     * @param input
     * @param budget
     * @return
     */
    public static double store (Scanner input, double budget) {
        System.out.print("\nEnter your choice: ");

        // get client input
        int option = input.nextInt();
        input.nextLine();

        item item = null;

        // switch case the option to buy the item the client wants respectively to their input
        switch (option) {
            case 1:
                item = (item) new weapon("Sword", "(Weapon)", 100, 10);
                break;
            case 2:
                item = (item) new armor("Shield", "(Armor)", 150, 15);
                break;
            case 3:
                item = (item) new potion("Health Potion", "(Potion)", 50, 50);
                break;
        }
        
        // return updated budget
        return budget - buy_item(budget, item);
    }
    
    /**
     * buy_item() method
     * check if the client has enough money to buy it
     * add the item to the inventory
     * return the price of the item
     * @param budget
     * @param item
     * @return
     */
    public static double buy_item(double budget, item item) {
        // check if client has enough money
        if (!(budget >= item.get_price())) return 0;

        // add item to inventory
        inventory.add_item(item);

        // return price of the item
        return item.get_price();
    }
}
