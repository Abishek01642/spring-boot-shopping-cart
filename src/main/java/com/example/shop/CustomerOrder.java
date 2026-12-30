package com.example.shop;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class CustomerOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private double total;
    private LocalDateTime createdAt = LocalDateTime.now();

    public Long getId() { return id; }
    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}