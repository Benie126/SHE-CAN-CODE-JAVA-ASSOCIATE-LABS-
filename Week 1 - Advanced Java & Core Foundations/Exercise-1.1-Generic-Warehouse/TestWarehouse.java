public class TestWarehouse {

    public static void main(String[] args) {

        WarehouseStore<Product> store = new WarehouseStore<>();

        store.addItem(new Product("P1", "Laptop", "Electronics", 1200.0));
        store.addItem(new Product("P2", "Rice", "Food", 20.0));
        store.addItem(new Product("P3", "Phone", "Electronics", 800.0));

        System.out.println("Food:");
        System.out.println(store.findByCategory("Food"));

        store.removeItem("P1");

        System.out.println("\nAfter removing P1:");
        System.out.println(store.findByCategory("Electronics"));

    }
}