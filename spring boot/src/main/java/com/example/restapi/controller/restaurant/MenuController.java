package com.example.restapi.controller.restaurant;

import com.example.restapi.model.restaurant.MenuItem;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    private List<MenuItem> menuItems = new ArrayList<>();
    private Long nextId = 1L;

    public MenuController() {
        initializeSampleMenuItems();
    }

    private void initializeSampleMenuItems() {
        menuItems.add(new MenuItem(nextId++, "Caesar Salad", "Fresh romaine lettuce with parmesan cheese and croutons", 8.99, "Appetizer", true));
        menuItems.add(new MenuItem(nextId++, "Garlic Bread", "Toasted bread with garlic butter and herbs", 4.99, "Appetizer", true));
        menuItems.add(new MenuItem(nextId++, "Grilled Salmon", "Atlantic salmon with lemon butter sauce", 18.99, "Main Course", true));
        menuItems.add(new MenuItem(nextId++, "Ribeye Steak", "12oz ribeye with mashed potatoes", 24.99, "Main Course", true));
        menuItems.add(new MenuItem(nextId++, "Chicken Alfredo", "Pasta with creamy alfredo sauce and grilled chicken", 16.99, "Main Course", false));
        menuItems.add(new MenuItem(nextId++, "Chocolate Cake", "Rich chocolate cake with vanilla frosting", 6.99, "Dessert", true));
        menuItems.add(new MenuItem(nextId++, "Ice Cream Sundae", "Vanilla ice cream with chocolate sauce and toppings", 5.99, "Dessert", true));
        menuItems.add(new MenuItem(nextId++, "Coffee", "Freshly brewed coffee", 2.99, "Beverage", true));
        menuItems.add(new MenuItem(nextId++, "Lemonade", "Fresh squeezed lemonade", 3.99, "Beverage", true));
    }

    @GetMapping
    public ResponseEntity<List<MenuItem>> getAllMenuItems() {
        return ResponseEntity.ok(menuItems);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MenuItem> getMenuItemById(@PathVariable Long id) {
        Optional<MenuItem> menuItem = menuItems.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst();
        
        return menuItem.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<MenuItem>> getMenuItemsByCategory(@PathVariable String category) {
        List<MenuItem> filteredItems = menuItems.stream()
                .filter(item -> item.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(filteredItems);
    }

    @GetMapping("/available")
    public ResponseEntity<List<MenuItem>> getAvailableMenuItems(@RequestParam(required = false) Boolean available) {
        List<MenuItem> filteredItems;
        
        if (available != null) {
            filteredItems = menuItems.stream()
                    .filter(item -> item.isAvailable() == available)
                    .collect(Collectors.toList());
        } else {
            filteredItems = menuItems.stream()
                    .filter(MenuItem::isAvailable)
                    .collect(Collectors.toList());
        }
        
        return ResponseEntity.ok(filteredItems);
    }

    @GetMapping("/search")
    public ResponseEntity<List<MenuItem>> searchMenuItemsByName(@RequestParam String name) {
        List<MenuItem> foundItems = menuItems.stream()
                .filter(item -> item.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(foundItems);
    }

    @PostMapping
    public ResponseEntity<MenuItem> addNewMenuItem(@RequestBody MenuItem menuItem) {
        menuItem.setId(nextId++);
        menuItems.add(menuItem);
        return new ResponseEntity<>(menuItem, HttpStatus.CREATED);
    }

    @PutMapping("/{id}/availability")
    public ResponseEntity<MenuItem> toggleItemAvailability(@PathVariable Long id) {
        Optional<MenuItem> menuItem = menuItems.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst();
        
        if (menuItem.isPresent()) {
            MenuItem item = menuItem.get();
            item.setAvailable(!item.isAvailable());
            return ResponseEntity.ok(item);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeMenuItem(@PathVariable Long id) {
        boolean removed = menuItems.removeIf(item -> item.getId().equals(id));
        
        if (removed) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
