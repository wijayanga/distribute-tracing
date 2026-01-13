package com.app.service;

import com.app.dto.ProductDto;
import com.app.model.Product;
import com.app.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class InventoryService {

    private final ProductRepository productRepository;

    public InventoryService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public void saveOrUpdateProduct(ProductDto dto) {
        Product product = productRepository.findById(dto.getId())
                .orElseGet(() -> new Product(dto.getId(), dto.getName(), 0));

        product.setName(dto.getName());
        product.setStock(product.getStock() + dto.getStock());

        productRepository.save(product);
    }

    public int getAvailableStock(String productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + productId));
        return product.getStock();
    }

    public void reserve(String productId, int quantity) throws Exception {
        TimeUnit.MILLISECONDS.sleep(50);

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found."));

        if (product.getStock() < quantity) {
            throw new RuntimeException("Insufficient stock for product " + productId + ". Available: " + product.getStock());
        }

        product.setStock(product.getStock() - quantity);
        productRepository.save(product);
    }
}

