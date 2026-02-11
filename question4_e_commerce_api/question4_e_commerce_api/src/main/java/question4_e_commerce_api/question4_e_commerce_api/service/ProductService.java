package question4_e_commerce_api.question4_e_commerce_api.service;

import question4_e_commerce_api.question4_e_commerce_api.model.Product;
import question4_e_commerce_api.question4_e_commerce_api.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    
    @Autowired
    private ProductRepository productRepository;

    // Get all products with pagination
    public List<Product> getAllProducts(int page, int limit) {
        List<Product> allProducts = productRepository.findAll();
        int startIndex = page * limit;
        int endIndex = Math.min(startIndex + limit, allProducts.size());
        
        if (startIndex >= allProducts.size()) {
            return List.of();
        }
        
        return allProducts.subList(startIndex, endIndex);
    }

    // Get product by ID
    public Optional<Product> getProductById(Long productId) {
        return productRepository.findById(productId);
    }

    // Get products by category
    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    // Get products by brand
    public List<Product> getProductsByBrand(String brand) {
        return productRepository.findByBrand(brand);
    }

    // Search products by keyword
    public List<Product> searchProducts(String keyword) {
        return productRepository.searchByKeyword(keyword);
    }

    // Get products by price range
    public List<Product> getProductsByPriceRange(Double minPrice, Double maxPrice) {
        return productRepository.findByPriceBetween(minPrice, maxPrice);
    }

    // Get in-stock products
    public List<Product> getInStockProducts() {
        return productRepository.findInStock();
    }

    // Add new product
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    // Update product
    public Optional<Product> updateProduct(Long productId, Product updatedProduct) {
        Optional<Product> existingProduct = productRepository.findById(productId);
        if (existingProduct.isPresent()) {
            updatedProduct.setProductId(productId);
            return Optional.of(productRepository.update(updatedProduct));
        }
        return Optional.empty();
    }

    // Update stock quantity
    public Optional<Product> updateStockQuantity(Long productId, int quantity) {
        Optional<Product> product = productRepository.findById(productId);
        if (product.isPresent()) {
            Product updatedProduct = product.get();
            updatedProduct.setStockQuantity(quantity);
            return Optional.of(productRepository.update(updatedProduct));
        }
        return Optional.empty();
    }

    // Delete product
    public boolean deleteProduct(Long productId) {
        return productRepository.delete(productId);
    }
}
