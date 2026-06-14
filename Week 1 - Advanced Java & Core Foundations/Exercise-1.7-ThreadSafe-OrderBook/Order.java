public class Order {

    private String id;
    private String type; // BUY or SELL

    public Order(String id, String type) {
        this.id = id;
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return type + " Order: " + id;
    }
}
