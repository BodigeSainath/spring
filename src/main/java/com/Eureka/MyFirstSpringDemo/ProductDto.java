package com.Eureka.MyFirstSpringDemo;

import jakarta.persistence.Column;
import org.hibernate.Internal;

public class ProductDto {
    private Integer id;


    private String productName;

    private String productDescription;

    private double price;

    private int quantity;

    public ProductDto() {}

    public String getProductName() {
        return productName;
    }

    public Integer getId() {
        return id;
    }

    public String getProductDescription() {
        return productDescription;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setProductDescription(String productDescription) {
        this.productDescription = productDescription;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
