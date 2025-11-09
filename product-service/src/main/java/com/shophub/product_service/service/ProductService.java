package com.shophub.product_service.service;

import com.shophub.product_service.exception.ProductNotFoundException;
import com.shophub.product_service.model.Product;
import com.shophub.product_service.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    //  1. Create or Update Product
    public Product createProduct(Product product){
        return productRepository.save(product);
    }
    // 2. Get all Products
    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }
    //  3. Get Product by ID
    public Product getProductById(Long id){
        Optional<Product> optionalProduct=productRepository.findById(id);
        return optionalProduct.orElseThrow(()-> new ProductNotFoundException("Product not found with ID : " + id));
    }
    // 4. Delete Product by ID
    public String deleteProduct(Long id){
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
            return "Product deleted successfully!";
        } else {
            return "Product not found!";
        }
    }
}
