package question3_restaurant_api.question3_restaurant_api;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    private final Map<Long, MenuItem> items = new ConcurrentHashMap<>();
    private final AtomicLong idGen = new AtomicLong(1);

    public MenuController() {
        // Seed at least 8 menu items across categories
        addSample("Coca-Cola", "Chilled soda", 2.50, "Beverage", true);
        addSample("Orange Juice", "Fresh squeezed orange juice", 3.50, "Beverage", true);
        addSample("Bruschetta", "Toasted bread with tomato and basil", 6.00, "Appetizer", true);
        addSample("Caesar Salad", "Romaine, parmesan, croutons", 7.50, "Appetizer", true);
        addSample("Grilled Salmon", "Served with lemon butter sauce", 18.00, "Main Course", true);
        addSample("Ribeye Steak", "12oz grilled ribeye", 24.00, "Main Course", false);
        addSample("Cheesecake", "Creamy New York cheesecake", 6.50, "Dessert", true);
        addSample("Chocolate Lava Cake", "Warm chocolate cake with molten center", 7.00, "Dessert", true);
    }

    private void addSample(String name, String desc, double price, String category, boolean available) {
        Long id = idGen.getAndIncrement();
        MenuItem m = new MenuItem(id, name, desc, price, category, available);
        items.put(id, m);
    }

    @GetMapping
    public List<MenuItem> getAll() {
        return new ArrayList<>(items.values());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MenuItem> getById(@PathVariable Long id) {
        MenuItem m = items.get(id);
        if (m == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(m);
    }

    @GetMapping("/category/{category}")
    public List<MenuItem> getByCategory(@PathVariable String category) {
        String catLower = category.toLowerCase();
        return items.values().stream()
                .filter(i -> i.getCategory() != null && i.getCategory().toLowerCase().equals(catLower))
                .collect(Collectors.toList());
    }

    @GetMapping("/available")
    public List<MenuItem> getByAvailability(@RequestParam boolean available) {
        return items.values().stream()
                .filter(i -> i.isAvailable() == available)
                .collect(Collectors.toList());
    }

    @GetMapping("/search")
    public List<MenuItem> searchByName(@RequestParam String name) {
        String q = name.toLowerCase();
        return items.values().stream()
                .filter(i -> i.getName() != null && i.getName().toLowerCase().contains(q))
                .collect(Collectors.toList());
    }

    @PostMapping
    public ResponseEntity<MenuItem> create(@RequestBody MenuItem newItem) {
        Long id = idGen.getAndIncrement();
        MenuItem item = new MenuItem(id, newItem.getName(), newItem.getDescription(), newItem.getPrice(), newItem.getCategory(), newItem.isAvailable());
        items.put(id, item);
        return ResponseEntity.status(HttpStatus.CREATED).body(item);
    }

    @PutMapping("/{id}/availability")
    public ResponseEntity<MenuItem> toggleAvailability(@PathVariable Long id) {
        MenuItem m = items.get(id);
        if (m == null) return ResponseEntity.notFound().build();
        m.setAvailable(!m.isAvailable());
        items.put(id, m);
        return ResponseEntity.ok(m);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        MenuItem removed = items.remove(id);
        if (removed == null) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }
}
