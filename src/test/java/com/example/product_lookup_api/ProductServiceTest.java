package com.example.product_lookup_api;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ProductServiceTest {

    private final ProductService productService = new ProductService();

    @Test
    void findsAnExistingSku() {
        assertEquals(new Product("C300", "Eraser"), productService.findBySku("C300"));
    }

    @Test
    void returnsNullForAnUnknownSku() {
        assertNull(productService.findBySku("D400"));
    }

    @Test
    void findsPencilBySku() {
        assertEquals(new Product("B200", "Pencil"), productService.findBySku("B200"));
    }

    @Test 
    void findAllReturnsThreeProducts() {
        assertEquals(3, productService.findAll().size());
    }

}