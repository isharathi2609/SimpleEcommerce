package Model;

public class CartItem {
    private String userEmail;
    private Product product;

    public CartItem(String userEmail, Product product) {
        this.userEmail = userEmail;
        this.product = product;
    }

    public String getUserEmail() { return userEmail; }
    public Product getProduct() { return product; }
}

