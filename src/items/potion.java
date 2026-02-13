package items;

// potion class extending from the abstract class item
public class potion extends item {
    // initialization variables
    private int restore;

    /**
     * potion constructor
     * @param name
     * @param description
     * @param price
     * @param restore
     */
    public potion (String name, String description, double price, int restore) {
        super(name, description, price);

        this.restore = restore;
    }

    @Override
    public String output() {
        String line;
        
        line = String.format("%s %s - Health Restore: %d - Price: %.2f Gold",
            name, description, restore, price
        );

        return line;
    }
}