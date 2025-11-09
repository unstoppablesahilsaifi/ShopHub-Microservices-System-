package com.shophub.order_service.service;

import com.shophub.order_service.model.Order;
import com.shophub.order_service.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private RestTemplate restTemplate;

    // ✅ Place Order
    public Order placeOrder(Long productId, Integer quantity) {
        // Product service call
        String productUrl = "http://product-service/api/products/" + productId;
        Map product = restTemplate.getForObject(productUrl, Map.class);


        if (product == null || product.get("id") == null) {
            throw new RuntimeException("Product not found in Product Service");
        }

        Double price = Double.parseDouble(product.get("price").toString());
        Double totalPrice = price * quantity;

        Order order = new Order(productId, quantity, totalPrice, LocalDateTime.now());
        return orderRepository.save(order);
    }

    // ✅ Get All Orders
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}
