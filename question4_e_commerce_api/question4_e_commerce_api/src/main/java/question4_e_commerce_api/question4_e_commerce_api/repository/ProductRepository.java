package question4_e_commerce_api.question4_e_commerce_api.repository;

import question4_e_commerce_api.question4_e_commerce_api.model.Product;
import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    // Create
    Product save(Product product);

    // Read
    Optional<Product> findById(Long productId);
    List<Product> findAll();
    List<Product> findByCategory(String category);
    List<Product> findByBrand(String brand);
    List<Product> findByPriceBetween(Double minPrice, Double maxPrice);
    List<Product> searchByKeyword(String keyword);
    List<Product> findInStock();

    // Update
    Product update(Product product);

    // Delete
    boolean delete(Long productId);
}
