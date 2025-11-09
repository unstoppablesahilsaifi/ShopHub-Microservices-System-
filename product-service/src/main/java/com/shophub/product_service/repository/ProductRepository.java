package com.shophub.product_service.repository;

import com.shophub.product_service.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {
    // JpaRepository se basic methods milte hain:
    // save(), findAll(), findById(), deleteById(), etc.

}
