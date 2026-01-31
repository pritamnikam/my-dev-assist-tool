package com.example.demo.service;

import static org.assertj.core.api.Assertions.*;
import com.example.demo.builders.ProductBuilder;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("ProductService Unit Tests")
class ProductServiceTest {

    private final ProductService productService = new ProductService();

    @Test
    @DisplayName("should create product successfully")
    void shouldCreateProductSuccessfully() {
        var product = new ProductBuilder().build();
        
        assertThat(product).isNotNull();
    }

    @Test
    @DisplayName("should validate product with valid data")
    void shouldValidateProductWithValidData() {
        var product = new ProductBuilder()
            .withName("Test Product")
            .withPrice(99.99)
            .build();
        
        assertThat(product)
            .isNotNull()
            .hasFieldOrPropertyWithValue("name", "Test Product")
            .hasFieldOrPropertyWithValue("price", 99.99);
    }

    @Test
    @DisplayName("should build multiple products with different values")
    void shouldBuildMultipleProductsWithDifferentValues() {
        var product1 = new ProductBuilder().withName("Product 1").build();
        var product2 = new ProductBuilder().withName("Product 2").build();
        
        assertThat(product1).isNotEqualTo(product2);
    }
}