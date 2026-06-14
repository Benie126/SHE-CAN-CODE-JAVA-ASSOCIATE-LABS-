import java.util.*;

public class ComparatorTest {

    public static void main(String[] args) {

        List<Product> products = new ArrayList<>();

        // 5 products (includes same category + null price edge case)
        products.add(new Product("P1", "Laptop", "Electronics", 1200.0));
        products.add(new Product("P2", "Phone", "Electronics", 800.0));
        products.add(new Product("P3", "TV", "Electronics", 1500.0));
        products.add(new Product("P4", "Rice", "Food", 30.0));
        products.add(new Product("P5", "Beans", "Food", null)); // edge case

        Comparator<Product> comparator =
                Comparator.comparing(Product::getCategory)
                        .thenComparing(
                                Comparator.comparing(
                                        Product::getPrice,
                                        Comparator.nullsLast(Comparator.reverseOrder())
                                )
                        );

        products.sort(comparator);

        for (Product p : products) {
            System.out.println(p);
        }
    }
}
