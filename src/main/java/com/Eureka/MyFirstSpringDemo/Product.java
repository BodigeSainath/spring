package com.Eureka.MyFirstSpringDemo;

import jakarta.persistence.*;
import org.hibernate.Internal;

@Entity
@Table(name="eurekhaproducts")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="product_Id")
    private Integer id;

    @Column(name="product_name")
    private String productName;

    @Column(name="description")
    private String productDescription;

    private double price;

    private int quantity;

    public Product() {}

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

