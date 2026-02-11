package question4_e_commerce_api.question4_e_commerce_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import question4_e_commerce_api.question4_e_commerce_api.model.Product;
import question4_e_commerce_api.question4_e_commerce_api.service.ProductService;

@SpringBootApplication
public class Question4ECommerceApiApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Question4ECommerceApiApplication.class, args);
		
		// Initialize test data
		ProductService productService = context.getBean(ProductService.class);
		initializeTestData(productService);
	}

	private static void initializeTestData(ProductService productService) {
		// Electronics - Apple
		Product p1 = new Product(null, "iPhone 15 Pro", "Latest flagship smartphone with advanced camera", 999.99, "Electronics", 50, "Apple");
		Product p2 = new Product(null, "iPad Air", "Powerful tablet for creative professionals", 599.99, "Electronics", 30, "Apple");

		// Electronics - Samsung
		Product p3 = new Product(null, "Samsung Galaxy S24", "High performance Android smartphone", 899.99, "Electronics", 45, "Samsung");
		Product p4 = new Product(null, "Samsung 65 inch TV", "4K Smart TV with excellent display", 799.99, "Electronics", 15, "Samsung");

		// Clothing - Nike
		Product p5 = new Product(null, "Nike Air Force 1", "Classic sneaker with timeless design", 129.99, "Clothing", 100, "Nike");
		Product p6 = new Product(null, "Nike Running Shoes", "Professional running shoes with comfort technology", 159.99, "Clothing", 60, "Nike");

		// Clothing - Adidas
		Product p7 = new Product(null, "Adidas Ultraboost", "Premium running shoes with boost technology", 189.99, "Clothing", 40, "Adidas");
		Product p8 = new Product(null, "Adidas Sports T-Shirt", "Lightweight breathable athletic shirt", 49.99, "Clothing", 150, "Adidas");

		// Home & Garden - Sony
		Product p9 = new Product(null, "Sony WH-1000XM5 Headphones", "Premium noise cancelling wireless headphones", 399.99, "Electronics", 20, "Sony");

		// Books & Media
		Product p10 = new Product(null, "The Art of Programming", "Comprehensive guide to software development and design patterns", 49.99, "Books", 200, "Tech Publisher");

		// Save all products
		productService.addProduct(p1);
		productService.addProduct(p2);
		productService.addProduct(p3);
		productService.addProduct(p4);
		productService.addProduct(p5);
		productService.addProduct(p6);
		productService.addProduct(p7);
		productService.addProduct(p8);
		productService.addProduct(p9);
		productService.addProduct(p10);

		System.out.println("Test data initialized successfully with 10 products!");
	}
}
