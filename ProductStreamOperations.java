import java.util.*;
import java.util.stream.*;
import java.util.Map.Entry;

class Product {
    String name;
    double price;
    String category;
    Product(String n, double p, String c) {
        name = n;
        price = p;
        category = c;
    }
    public String toString() {
        return name + " (" + category + ") " + price;
    }
}

public class ProductStreamOperations {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
            new Product("Laptop", 80000, "Electronics"),
            new Product("Phone", 60000, "Electronics"),
            new Product("Shoes", 4000, "Fashion"),
            new Product("Watch", 12000, "Fashion"),
            new Product("Mixer", 3000, "Home"),
            new Product("TV", 55000, "Electronics"),
            new Product("Sofa", 25000, "Home")
        );

        System.out.println("Group by Category:");
        Map<String, List<Product>> grouped = products.stream()
                .collect(Collectors.groupingBy(p -> p.category));
        grouped.forEach((cat, list) -> {
            System.out.println(cat + ": " + list);
        });

        System.out.println("\nMost Expensive Product in Each Category:");
        Map<String, Optional<Product>> maxByCategory = products.stream()
                .collect(Collectors.groupingBy(p -> p.category,
                        Collectors.maxBy(Comparator.comparingDouble(p -> p.price))));
        maxByCategory.forEach((cat, prod) -> 
            System.out.println(cat + ": " + prod.get().name + " - " + prod.get().price));

        double avgPrice = products.stream()
                .collect(Collectors.averagingDouble(p -> p.price));
        System.out.println("\nAverage Price of All Products: " + avgPrice);
    }
}

