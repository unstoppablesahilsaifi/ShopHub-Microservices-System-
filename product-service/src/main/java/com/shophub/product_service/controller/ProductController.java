package com.shophub.product_service.controller;

import com.shophub.product_service.model.Product;
import com.shophub.product_service.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    private ProductService productService;
     // Add Product
    @PostMapping
    public Product createProductController(@Valid  @RequestBody Product product){
        return productService.createProduct(product);
    }
    // Get All Product
    @GetMapping
    public List<Product> getAllProductController(){
        return productService.getAllProducts();
    }
    // Get Product By Id
    @GetMapping("/{id}")
    public Product getProductByIdController(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    //  Delete Product by ID
    @DeleteMapping("/{id}")
    public String deleteProductController(@PathVariable Long id) {
        return productService.deleteProduct(id);
    }

}
