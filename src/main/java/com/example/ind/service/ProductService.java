package com.example.ind.service;

import com.example.ind.dto.CreateProductRequest;
import com.example.ind.dto.ProductDto;
import com.example.ind.entity.Product;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.ind.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    // Constructor injection (industry standard, avoids @Autowired on fields)
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional // Ensures the operation is atomic
    public ProductDto createProduct(CreateProductRequest request) {
        // Business validation could go here

        Product product = new Product(
                request.sku(),
                request.name(),
                request.priceInCents()
        );

        Product savedProduct = productRepository.save(product);

        return new ProductDto(
                savedProduct.getSku(),
                savedProduct.getName(),
                savedProduct.getPriceInCents()
        );
    }

    @Transactional(readOnly = true) // Optimizes DB performance for read operations
    public ProductDto getProductBySku(String sku) {
        return productRepository.findBySku(sku)
                .map(p -> new ProductDto(p.getSku(), p.getName(), p.getPriceInCents()))
                .orElseThrow(() -> new RuntimeException("Product not found")); // Use a custom exception in a real app
    }
}
