package com.example.restapi.controller.ecommerce;

import com.example.restapi.model.ecommerce.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private List<Product> products = new ArrayList<>();
    private Long nextId = 1L;

    public ProductController() {
        initializeSampleProducts();
    }

    private void initializeSampleProducts() {
        products.add(new Product(nextId++, "Laptop Pro", "High-performance laptop with 16GB RAM", 1299.99, "Electronics", 15, "TechBrand"));
        products.add(new Product(nextId++, "Wireless Mouse", "Ergonomic wireless mouse", 29.99, "Electronics", 50, "TechBrand"));
        products.add(new Product(nextId++, "Running Shoes", "Comfortable running shoes for athletes", 89.99, "Sports", 25, "SportMax"));
        products.add(new Product(nextId++, "Yoga Mat", "Non-slip yoga mat", 34.99, "Sports", 40, "FitGear"));
        products.add(new Product(nextId++, "Coffee Maker", "Automatic coffee maker with timer", 79.99, "Home", 0, "HomeTech"));
        products.add(new Product(nextId++, "Desk Lamp", "LED desk lamp with adjustable brightness", 45.99, "Home", 30, "BrightLight"));
        products.add(new Product(nextId++, "Backpack", "Water-resistant backpack for travel", 59.99, "Travel", 20, "TravelPro"));
        products.add(new Product(nextId++, "Smartphone", "Latest smartphone with 5G", 899.99, "Electronics", 10, "TechBrand"));
        products.add(new Product(nextId++, "Headphones", "Noise-cancelling wireless headphones", 199.99, "Electronics", 35, "AudioTech"));
        products.add(new Product(nextId++, "Water Bottle", "Insulated water bottle", 24.99, "Sports", 60, "FitGear"));
        products.add(new Product(nextId++, "T-Shirt", "Cotton t-shirt in various colors", 19.99, "Clothing", 100, "FashionHub"));
        products.add(new Product(nextId++, "Jeans", "Classic denim jeans", 49.99, "Clothing", 45, "FashionHub"));
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int limit) {
        
        int startIndex = page * limit;
        int endIndex = Math.min(startIndex + limit, products.size());
        
        if (startIndex >= products.size()) {
            return ResponseEntity.ok(new ArrayList<>());
        }
        
        List<Product> paginatedProducts = products.subList(startIndex, endIndex);
        return ResponseEntity.ok(paginatedProducts);
    }

    @GetMapping("/{productId}")
    public ResponseEntity<Product> getProductById(@PathVariable Long productId) {
        Optional<Product> product = products.stream()
                .filter(p -> p.getProductId().equals(productId))
                .findFirst();
        
        return product.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product>> getProductsByCategory(@PathVariable String category) {
        List<Product> filteredProducts = products.stream()
                .filter(product -> product.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(filteredProducts);
    }

    @GetMapping("/brand/{brand}")
    public ResponseEntity<List<Product>> getProductsByBrand(@PathVariable String brand) {
        List<Product> filteredProducts = products.stream()
                .filter(product -> product.getBrand().equalsIgnoreCase(brand))
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(filteredProducts);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam String keyword) {
        List<Product> foundProducts = products.stream()
                .filter(product -> 
                    product.getName().toLowerCase().contains(keyword.toLowerCase()) ||
                    product.getDescription().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(foundProducts);
    }

    @GetMapping("/price-range")
    public ResponseEntity<List<Product>> getProductsByPriceRange(
            @RequestParam Double min, 
            @RequestParam Double max) {
        List<Product> filteredProducts = products.stream()
                .filter(product -> product.getPrice() >= min && product.getPrice() <= max)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(filteredProducts);
    }

    @GetMapping("/in-stock")
    public ResponseEntity<List<Product>> getInStockProducts() {
        List<Product> inStockProducts = products.stream()
                .filter(product -> product.getStockQuantity() > 0)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(inStockProducts);
    }

    @PostMapping
    public ResponseEntity<Product> addNewProduct(@RequestBody Product product) {
        product.setProductId(nextId++);
        products.add(product);
        return new ResponseEntity<>(product, HttpStatus.CREATED);
    }

    @PutMapping("/{productId}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long productId, @RequestBody Product updatedProduct) {
        Optional<Product> existingProduct = products.stream()
                .filter(p -> p.getProductId().equals(productId))
                .findFirst();
        
        if (existingProduct.isPresent()) {
            Product product = existingProduct.get();
            product.setName(updatedProduct.getName());
            product.setDescription(updatedProduct.getDescription());
            product.setPrice(updatedProduct.getPrice());
            product.setCategory(updatedProduct.getCategory());
            product.setStockQuantity(updatedProduct.getStockQuantity());
            product.setBrand(updatedProduct.getBrand());
            
            return ResponseEntity.ok(product);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{productId}/stock")
    public ResponseEntity<Product> updateStockQuantity(
            @PathVariable Long productId, 
            @RequestParam int quantity) {
        Optional<Product> existingProduct = products.stream()
                .filter(p -> p.getProductId().equals(productId))
                .findFirst();
        
        if (existingProduct.isPresent()) {
            Product product = existingProduct.get();
            product.setStockQuantity(quantity);
            return ResponseEntity.ok(product);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long productId) {
        boolean removed = products.removeIf(product -> product.getProductId().equals(productId));
        
        if (removed) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
