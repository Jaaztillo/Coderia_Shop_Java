package items;

// abstract class item for simplicity when making other classes
public abstract class item {
    // initialization variables
    protected String name;
    protected String description;

    protected double price;

    /**
     * item constructor
     * @param name
     * @param description
     * @param price
     */
    public item (String name, String description, double price) {
        this.name = name;
        this.description = description;
        this.price = price;
    }

    /**
     * abstract output method
     * other classes inherit this method and override it to output the items values
     * @return
     */
    public abstract String output();

    /**
     * get_price method
     * return the price of the item
     * @return
     */
    public double get_price() {
        return price;
    }
}
