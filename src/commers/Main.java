package commers;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Category> categoryList = new ArrayList<>();

        Category electronic = new Category("전자");
        Category cloths = new Category("의류");
        Category food = new Category("식품");

        categoryList.add(electronic);
        categoryList.add(cloths);
        categoryList.add(food);

        food.getProductList().add(new Product("apple", 1500, "상콤", 1));
        food.getProductList().add(new Product("pear", 2200, "달달", 2));
        food.getProductList().add(new Product("orange", 700, "시큼", 3));
        food.getProductList().add(new Product("carrot", 1000, "떪음", 4));

        CommerceSystem commerceSystem = new CommerceSystem(categoryList);
        commerceSystem.start();
    }
}//
