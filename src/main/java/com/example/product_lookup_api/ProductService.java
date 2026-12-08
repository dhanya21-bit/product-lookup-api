package com.example.product_lookup_api;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final Map<String, Product> products = Map.of(
            "A100", new Product("A100", "Notebook"),
            "B200", new Product("B200", "Pencil"),
            "C300", new Product("C300", "Eraser"));

    public Product findBySku(String sku) {
        return products.get(sku);
    }

    public List<Product> findAll() {
        List<Product> result = new ArrayList<>(); // 1. empty list

        for (Product p : products.values()) { // 2. visit each product
            result.add(p); // 3. add to the list
        }

        return result; // 4. hand back the list
    }

}