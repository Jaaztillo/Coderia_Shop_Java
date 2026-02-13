package items;

// armor class extending from the abstract class item
public class armor extends item {
    // initialization variables
    private int defense_boost;

    /**
     * armor constructor
     * @param name
     * @param description
     * @param price
     * @param defense_boost
     */
    public armor (String name, String description, double price, int defense_boost) {
        super(name, description, price);

        this.defense_boost = defense_boost;
    }

    @Override
    public String output() {
        String line;
        
        line = String.format("%s %s - Defense Boost: %d - Price: %.2f Gold",
            name, description, defense_boost, price
        );

        return line;
    }
}
