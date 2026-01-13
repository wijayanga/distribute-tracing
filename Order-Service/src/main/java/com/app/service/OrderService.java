package com.app.service;

import com.app.model.Order;
import com.app.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.reactive.function.client.WebClient;
@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final WebClient webClient;

    public OrderService(
            OrderRepository orderRepository,
            WebClient.Builder webClientBuilder,
            @Value("${inventory-service.url}") String inventoryServiceUrl) {
        this.orderRepository = orderRepository;
        this.webClient = webClientBuilder.baseUrl(inventoryServiceUrl).build();
    }

    public Order createOrder(String customerId, String productId, int quantity) throws Exception {
        Order order = new Order(customerId, productId, quantity, "PENDING");
        orderRepository.save(order);
        try {
            webClient.post()
                    .uri("/api/inventory/reserve?productId={id}&quantity={q}", productId, quantity)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            order.setStatus("PLACED_AND_RESERVED");
        } catch (RestClientException e) {
            throw new Exception("Inventory Service Failed: " + e.getMessage());
        }

        orderRepository.save(order);
        return order;
    }
}