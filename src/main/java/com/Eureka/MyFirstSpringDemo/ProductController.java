package com.Eureka.MyFirstSpringDemo;

import Dto.Product;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("Product")
public class ProductController {

    ProductService productService;
    IProductImpl iProduct;
    public ProductController(ProductService productService,IProductImpl iProduct ) {
        this.productService = productService;
        this.iProduct=iProduct;
    }

    // Get All Products
    @GetMapping
    public List<Product> GetProducts() {
        return productService.GetProducts();
    }
    @GetMapping("/dto")
    public List<ProductDto> GetAllProducts() {
        return iProduct.getAllProducts();
    }
    // Get Product By Id
    @GetMapping("{id}")
    public Product GetProductById(@PathVariable int id) {
        return productService.GetProductById(id);
    }
    // Add Product
    @PostMapping()
    public void AddProduct(@RequestBody Product product) {
        productService.AddProduct(product);
    }
    // Delete Product
    @DeleteMapping("{id}")
    public void DeleteProduct(@PathVariable int id) {
        productService.DeleteProduct(id);
    }
    // Update Product
    @PutMapping()
    public void UpdateProduct(@RequestBody Product product) {
        productService.UpdateProduct(product);
    }
}