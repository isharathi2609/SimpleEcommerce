package Service;

import java.util.ArrayList;
import Model.*;

public class DataStorage {

    public static ArrayList<User> users = new ArrayList<>();
    public static ArrayList<Product> products = new ArrayList<>();
    public static ArrayList<CartItem> cartItems = new ArrayList<>();
    public static ArrayList<Order> orders = new ArrayList<>();

    static {
        // Add some default products
        products.add(new Product(1, "Laptop", "Good laptop", 50000));
        products.add(new Product(2, "Mobile", "Android phone", 20000));
        products.add(new Product(3, "Headphones", "Wireless", 2000));
    }
}
