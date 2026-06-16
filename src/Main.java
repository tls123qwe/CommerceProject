import com.example.commerce.Category;
import com.example.commerce.CommerceSystem;
import com.example.commerce.Product;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // 키오스크 기능 구현하기
        // 압력, 출력, 각 메뉴관리, 전체 메뉴 관리 등
        // 예외처리는 기본적인건 하고 나머진 알아서

        // 제품 정보를 관리하기 위한 리스트 생성
        List<Category> categoryList = new ArrayList<>();

        // 카테고리 등록
        Category electronic = new Category("전자제품");
        Category clothes = new Category("의류");
        Category food = new Category("식품");

        // 제품 등록
        electronic.getProductList().add(new Product("Galaxy S25",
                1200000, "Android phone", 10));
        electronic.getProductList().add(new Product("iPhone 6",
                1350000, "Apple phone", 60));
        electronic.getProductList().add(new Product("MacBook Pro",
                2400000, "Apple Notebook", 78));
        electronic.getProductList().add(new Product("GalaxyBook",
                2000000, "Android Notebook", 46));

        categoryList.add(electronic);
        categoryList.add(clothes);
        categoryList.add(food);

        // 등록된 제품 리스트를 참조하면서 직원 시스템 생성
        CommerceSystem commerceSystem = new CommerceSystem(categoryList);

        // 직원 시스템 사용(리스트 출력)
        commerceSystem.start();
    }
}
