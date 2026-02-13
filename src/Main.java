/**
 * Author: Trnity_0x01
 * Description: practicing for skillsUSA regionals
 */

// Import scanner for input
import java.util.Scanner;

public class Main {
    // Menu String
    private static String menu = "\nChoose an option:\n1. View Store\n2. View Current Inventory\n3. Check Budget\n4. Exit Shop";

    // Initialize budget
    private static double budget = 0;

    // Input for client
    private static final Scanner input = new Scanner(System.in);

    /**
     * Main Method
     *  Set budget from 100 to 500 Gold
     *  Display Main Menu
     * @param args
     */
    public static void main(String[] args) {
        budget = (int) (Math.random() * 401 + 100);
        main_menu();
    }

    /**
     * Displays main menu and redirects client to other methods
     */
    public static void main_menu () {
        System.out.printf("Welcome, Hero! Your starting budget is: %.2f Gold\n", budget);

        menu:
        while (true) {
            // display menu
            System.out.println(menu);

            System.out.print("\nEnter your choice: ");

            // get client input
            int option = input.nextInt();
            input.nextLine();

            // switch case the option to redirect the client respectively to their input
            switch (option) {
                case 1:
                    // client views the store
                    view_store();
                    break;
                case 2:
                    // client views their current inventory
                    inventory.display();
                    break;
                case 3:
                    // client views their remaining budget
                    System.out.printf("\nYour remaining budget: %.2f Gold\n", budget);
                    break;
                default:
                    // client exits mthe shop
                    exit_shop();
                    break menu;
            }
        }
    }

    /**
     * Display the store
     * Buy item and add it to the inventory
     */
    public static void view_store() {
        // display shop
        shop.display();

        // update budget after buying item
        budget = shop.store(input, budget);
    }

    /**
     * display the clients inventory
     * display the clients remaining budget
     * exit the program
     */
    public static void exit_shop() {
        System.out.println("Exiting Shop...");

        System.out.println("\n--- Final Stats ---");
        System.out.println("- Inventory:");

        // display inventory
        inventory.display();

        // display budget
        System.out.printf("\n- Remaining Budget: %.2f Gold\n", budget);
    }
}
