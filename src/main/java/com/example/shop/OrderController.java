package com.example.shop;

import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderRepository orders;
    private final ProductRepository products;

    public OrderController(OrderRepository orders, ProductRepository products) {
        this.orders = orders;
        this.products = products;
    }

    @GetMapping
    public List<CustomerOrder> all() {
        return orders.findAll();
    }

    @PostMapping
    public CustomerOrder place(@RequestBody Map<Long, Integer> cart) {
        if (cart.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cart is empty");
        }
        double total = 0;
        for (var item : cart.entrySet()) {
            Product p = products.findById(item.getKey()).orElseThrow(
                    () -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Product not found"));
            if (item.getValue() < 1) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Wrong quantity");
            }
            total += p.getPrice() * item.getValue();
        }
        CustomerOrder order = new CustomerOrder();
        order.setTotal(total);
        return orders.save(order);
    }
}