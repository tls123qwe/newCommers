package commers;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Product> productList = new ArrayList<>();

        CommerceSystem commerceSystem = new CommerceSystem(productList);

        productList.add(new Product("apple", 1500, "상콤", 1));
        productList.add(new Product("pear", 2200, "달달", 2));
        productList.add(new Product("orange", 700, "시큼", 3));
        productList.add(new Product("carrot", 1000, "시원", 4));

        commerceSystem.start();
    }
}
