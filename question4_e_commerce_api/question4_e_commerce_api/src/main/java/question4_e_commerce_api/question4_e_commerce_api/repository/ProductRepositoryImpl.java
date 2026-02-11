package question4_e_commerce_api.question4_e_commerce_api.repository;

import question4_e_commerce_api.question4_e_commerce_api.model.Product;
import org.springframework.stereotype.Repository;
import java.util.*;
import java.util.stream.Collectors;

@Repository
public class ProductRepositoryImpl implements ProductRepository {
    
    private final Map<Long, Product> products = new LinkedHashMap<>();
    private Long nextId = 1L;

    @Override
    public Product save(Product product) {
        if (product.getProductId() == null) {
            product.setProductId(nextId++);
        }
        products.put(product.getProductId(), product);
        return product;
    }

    @Override
    public Optional<Product> findById(Long productId) {
        return Optional.ofNullable(products.get(productId));
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(products.values());
    }

    @Override
    public List<Product> findByCategory(String category) {
        return products.values().stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    @Override
    public List<Product> findByBrand(String brand) {
        return products.values().stream()
                .filter(p -> p.getBrand().equalsIgnoreCase(brand))
                .collect(Collectors.toList());
    }

    @Override
    public List<Product> findByPriceBetween(Double minPrice, Double maxPrice) {
        return products.values().stream()
                .filter(p -> p.getPrice() >= minPrice && p.getPrice() <= maxPrice)
                .collect(Collectors.toList());
    }

    @Override
    public List<Product> searchByKeyword(String keyword) {
        String lowerKeyword = keyword.toLowerCase();
        return products.values().stream()
                .filter(p -> p.getName().toLowerCase().contains(lowerKeyword) ||
                        p.getDescription().toLowerCase().contains(lowerKeyword))
                .collect(Collectors.toList());
    }

    @Override
    public List<Product> findInStock() {
        return products.values().stream()
                .filter(p -> p.getStockQuantity() > 0)
                .collect(Collectors.toList());
    }

    @Override
    public Product update(Product product) {
        if (products.containsKey(product.getProductId())) {
            products.put(product.getProductId(), product);
            return product;
        }
        return null;
    }

    @Override
    public boolean delete(Long productId) {
        return products.remove(productId) != null;
    }
}
