package com.example.demo.builders;

import com.example.demo.model.Product;

public class ProductBuilder {
private String name = "Default Product";
    private Double price = 99.99;

    public static ProductBuilder aProduct() { return new ProductBuilder(); }
    public ProductBuilder withName(String name) { this.name = name; return this; }
    public ProductBuilder withPrice(double price) {
    this.price = price;
    return this;
}

    public Product build() {
        Product p = new Product();
        p.setName(name);
        p.setPrice(price);
        return p;
    }
}
