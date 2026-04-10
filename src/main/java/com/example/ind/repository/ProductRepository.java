package com.example.ind.repository;

import com.example.ind.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Use Optional to handle nulls gracefully
    Optional<Product> findBySku(String sku);
}
