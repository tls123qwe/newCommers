package commers;

public class Product {

    private String productName;
    private int price;
    private String description;
    private int stock;


    public Product(String productName, int price, String description, int stock) {

        this.productName = productName;
        this.price = price;
        this.description = description;
        this.stock = stock;
    }

    public String getProductName() {
        return productName;
    }

    public int getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }

    public int getStock() {
        return stock;
    }
}
