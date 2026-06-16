package com.example.commerce;

import java.util.ArrayList;
import java.util.List;

public class Category {
    private String categoryName;
    private List<Product> productList;

    public Category(String categoryName) {
        this.categoryName = categoryName;
        this.productList = new ArrayList<>();
    }

    // 카테고리 종류 반환
    public String getCategoryName() {
        return categoryName;
    }

    // 카테고리 전체 선택 반환
    public List<Product> getProductList() {
        return productList;
    }
}
