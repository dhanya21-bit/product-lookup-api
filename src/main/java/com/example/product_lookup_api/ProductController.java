package com.example.product_lookup_api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;

@RestController
public class ProductController {
private final ProductService productService;

public ProductController(ProductService productService) {
    this.productService = productService;
}

    @GetMapping("/products/SKU123")
    public Product getProduct() {
        return new Product("SKU123", "Safety Gloves");
    }


  @GetMapping("/products/{sku}")
public ResponseEntity<Product> getProductBySku(@PathVariable("sku") String sku) {
    Product product = productService.findBySku(sku);

    if (product == null) {
        return ResponseEntity.notFound().build();
    }

    return ResponseEntity.ok(product);
}

@GetMapping ("/products")
public ResponseEntity<List<Product>> getAllProducts() {
    List<Product> products = productService.findAll();
    return ResponseEntity.ok(products);
}

}