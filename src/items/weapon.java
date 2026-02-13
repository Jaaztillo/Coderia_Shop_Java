package items;

// weapon class extending from the abstract class item
public class weapon extends item {
    // initialization variables
    private int attack_boost;

    /**
     * weapon constructor
     * @param name
     * @param description
     * @param price
     * @param attack_boost
     */
    public weapon (String name, String description, double price, int attack_boost) {
        super(name, description, price);

        this.attack_boost = attack_boost;
    }

    @Override
    public String output() {
        String line;
        
        line = String.format("%s %s - Attack Boost: %d - Price: %.2f Gold",
            name, description, attack_boost, price
        );

        return line;
    }
}
