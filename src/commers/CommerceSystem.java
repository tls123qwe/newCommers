package commers;

import java.util.List;
import java.util.Scanner;

public class CommerceSystem {

    // 리스트 필드만들었고
    private List<Product> productList;
    // 생성자 만들었고

    public CommerceSystem(List<Product> productList) {
        this.productList = productList;
    }

    public void start() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            for (int i = 0; i < productList.size(); i++) {

                // number에  상품 리스트에 상품 정보를 선언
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
