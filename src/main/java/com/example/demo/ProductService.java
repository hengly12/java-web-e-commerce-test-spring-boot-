package com.example.demo;

import com.example.demo.Product;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ProductService {
    private Map<Long, Product> products = new HashMap<>();

    public ProductService() {
        products.put(1L, new Product(1L, "Wireless Headphones", 79.99, "Electronics", 15, 
            "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=400", "High-quality wireless headphones with noise cancellation"));
        products.put(2L, new Product(2L, "Smart Watch", 199.99, "Electronics", 8, 
            "https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=400", "Feature-rich smartwatch with health tracking"));
        products.put(3L, new Product(3L, "Running Shoes", 89.99, "Sports", 20, 
            "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=400", "Comfortable running shoes for all terrains"));
        products.put(4L, new Product(4L, "Coffee Maker", 49.99, "Home", 12, 
            "https://images.unsplash.com/photo-1517668808822-9ebb02f2a0e6?w=400", "Automatic coffee maker with timer"));
        products.put(5L, new Product(5L, "Backpack", 39.99, "Accessories", 25, 
            "https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=400", "Durable backpack with multiple compartments"));
        products.put(6L, new Product(6L, "Desk Lamp", 29.99, "Home", 30, 
            "https://images.unsplash.com/photo-1507473885765-e6ed057f782c?w=400", "LED desk lamp with adjustable brightness"));
        products.put(7L, new Product(7L, "Yoga Mat", 24.99, "Sports", 18, 
            "https://images.unsplash.com/photo-1601925260368-ae2f83cf8b7f?w=400", "Non-slip yoga mat for all exercises"));
        products.put(8L, new Product(8L, "Bluetooth Speaker", 59.99, "Electronics", 10, 
            "https://images.unsplash.com/photo-1608043152269-423dbba4e7e1?w=400", "Portable speaker with powerful sound"));
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(products.values());
    }

    public Product getProductById(Long id) {
        return products.get(id);
    }

    public List<String> getAllCategories() {
        return products.values().stream()
                .map(Product::getCategory)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }
}
