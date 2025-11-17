import java.util.*;

class Product {
    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class Activity6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Product> products = new ArrayList<>();
        products.add(new Product("Keyboard", 500));
        products.add(new Product("Mouse", 150));
        products.add(new Product("Monitor", 3500));
        products.add(new Product("USB Cable", 80));
        products.add(new Product("Headset", 900));

        System.out.print("Enter price limit: ");
        double limit = sc.nextDouble();

        long count = products.stream()
                .filter(p -> p.price > limit)
                .count();

        System.out.println("Number of products more expensive than " + limit + ": " + count);
    }
}