package com.app.controller;

import com.app.dto.ProductDto;
import com.app.service.InventoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping("/add")
    public ResponseEntity<String> addProduct(@RequestBody ProductDto productDto) {
        try {
            inventoryService.saveOrUpdateProduct(productDto);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("Product " + productDto.getId() + " added/updated successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to add product: " + e.getMessage());
        }
    }

    @GetMapping("/{productId}/stock")
    public ResponseEntity<Integer> getAvailableStock(@PathVariable String productId) {
        try {
            int stock = inventoryService.getAvailableStock(productId);
            return ResponseEntity.ok(stock);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    @PostMapping("/reserve")
    public ResponseEntity<String> reserveStock(
            @RequestParam String productId,
            @RequestParam int quantity) {
        try {
            inventoryService.reserve(productId, quantity);
            return ResponseEntity.ok("Stock reserved successfully for " + productId);
        } catch (Exception e) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Inventory reservation failed: " + e.getMessage(), e);
        }
    }
}