package commers;

import java.util.ArrayList;
import java.util.List;

public class Category {
    private String categoryName;
    private List<Product> productList;

    public Category(String categoryName) {
        this.categoryName = categoryName;
        this.productList = new ArrayList<>();
    }

    public String getCategoryName() {
        return categoryName;
    }

    public List<Product> getProductList() {
        return productList;
    }
}
