package com.app.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.util.UUID;

@Entity(name = "T_ORDERS")
public class Order {
    @Id
    private String id = UUID.randomUUID().toString();
    private String customerId;
    private String productId;
    private int quantity;
    private String status;

    public Order() {}

    public Order(String customerId, String productId, int quantity, String status) {
        this.customerId = customerId;
        this.productId = productId;
        this.quantity = quantity;
        this.status = status;
    }
    public String getId() { return id; }
    public String getProductId() { return productId; }
    public int getQuantity() { return quantity; }
    public void setStatus(String status) { this.status = status; }
    public String getStatus() { return status; }
}
