package com.Eureka.MyFirstSpringDemo;

import Dto.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    List<Product> products = new ArrayList<>();


    public ProductService() {

        Product p1 = new Product();
        p1.ProductId = 1;
        p1.ProductName = "Laptop";
        p1.ProductPrice = 50000;
        p1.ProductCategory = "Electronics";

        Product p2 = new Product();
        p2.ProductId = 2;
        p2.ProductName = "Shoes";
        p2.ProductPrice = 3000;
        p2.ProductCategory = "Footwear";

        Product p3 = new Product();
        p3.ProductId = 3;
        p3.ProductName = "Mobile";
        p3.ProductPrice = 25000;
        p3.ProductCategory = "Electronics";

        products.add(p1);
        products.add(p2);
        products.add(p3);
    }


    // Get All Products
    public List<Product> GetProducts() {
        return products;
    }
    // Get Product By Id using Stream API
    public Product GetProductById(int id) {
        return products
                .stream()
                .filter(x -> x.ProductId == id)
                .findFirst()
                .orElse(null);
    }
    // Get Products By Category
    public List<Product> GetProductsByCategory(String category) {
        return products
                .stream()
                .filter(x -> x.ProductCategory.equalsIgnoreCase(category))
                .toList();
    }
    // Add Product
    public void AddProduct(Product product) {
        products.add(product);
    }
    // Delete Product using Stream API
    public void DeleteProduct(int id) {
        products.removeIf(x -> x.ProductId == id);
    }
    // Update Product
    public void UpdateProduct(Product product) {

        products.stream()
                .filter(x -> x.ProductId == product.ProductId)
                .findFirst()
                .ifPresent(x -> {

                    x.ProductName = product.ProductName;
                    x.ProductPrice = product.ProductPrice;
                    x.ProductCategory = product.ProductCategory;

                });
    }


}