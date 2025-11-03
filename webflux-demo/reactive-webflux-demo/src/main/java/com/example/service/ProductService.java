package com.example.service;

import com.example.model.Product;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class ProductService {

    private final List<Product> products = List.of(
    new Product("1", "Laptop", 1200.00),
    new Product("2", "Smartphone", 800.00),
    new Product("3", "Tablet", 600.00),
    new Product("4", "Monitor", 300.00),
    new Product("5", "Keyboard", 50.00)
);

    public Flux<Product> getAllProducts() {
        return Flux.fromIterable(products);
    }

    public Mono<Product> getProductById(String id) {
        return Flux.fromIterable(products)
                .filter(p -> p.getId().equals(id))
                .next();
    }
}