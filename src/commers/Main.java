package commers;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<Product> productList = new ArrayList<>();

        productList.add(new Product("apple", 1500, "상콤", 1));
        productList.add(new Product("pear", 2200, "달달", 2));
        productList.add(new Product("orange", 700, "시큼", 3));
        productList.add(new Product("carrot", 1000, "시원", 4));


        while (true) {
            for (int i = 0; i < productList.size(); i++) {

                // numder에  상품 리스트에 상품 정보를 선언
                Product number = productList.get(i);

                System.out.printf("%d. %-10s | %,10d원 | %s%n",
                        i + 1, number.getProductName(), number.getPrice(), number.getDescription());
            }
            System.out.println("0. 종료 | 종료하기");
            int exit = sc.nextInt();
            if (exit == 0) break;
        }
        System.out.println("커머스를 종료 합니다.");
    }
}
