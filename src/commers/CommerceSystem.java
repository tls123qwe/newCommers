package commers;

import java.util.List;
import java.util.Scanner;

public class CommerceSystem {

    // 리스트 필드만들었고
    private final List<Category> categoryList;
    // 생성자 만들었고

    public CommerceSystem(List<Category> categoryList) {
        this.categoryList = categoryList;
    }

    public void start() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            // 카테고리 출력 선택
            for (int i = 0; i < categoryList.size(); i++) {
                System.out.println((i + 1) + ". " + categoryList.get(i).getCategoryName());
            }
            System.out.println("0. 종료 | 프로그램 종료하기");
            System.out.println("카테고리 선택: ");
            int choice = sc.nextInt();
            // 종료 선택 시
            if (choice == 0) {
                System.out.println("커머스를 종료 합니다.");
                break;
            }
            // 카테고리 선택
            Category selected = categoryList.get(choice - 1);
            System.out.println();
            System.out.println("[" + selected.getCategoryName() + "]");
            System.out.println();

            while (true) {

                List<Product> products = selected.getProductList();

                for (int i = 0; i < products.size(); i++) {

                    Product product = products.get(i);

                    System.out.printf(
                            "%d. %-10s | %,6d원 | %s%n",
                            i + 1,
                            product.getProductName(),
                            product.getPrice(),
                            product.getDescription());
                }

                System.out.println("0. 뒤로가기");
                System.out.println();
                System.out.print("원하는 상품 선택: ");
                int productChoice = sc.nextInt();

                if (productChoice == 0) {
                    break;
                }
                Product selectedProduct = products.get(productChoice - 1);

                System.out.printf("선택된 상품: %-12s | %,d원 | %s | 재고: %d개%n",
                        selectedProduct.getProductName(),
                        selectedProduct.getPrice(),
                        selectedProduct.getDescription(),
                        selectedProduct.getStock());

                System.out.println();
            }
        }
        sc.close();
    }
} //