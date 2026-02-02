package com.jts.springboot4_npe.product;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
	
	private final List<Product> products = List.of(
		new Product(1, "Laptop", 1200.00),
		new Product(2, "Smartphone", 800.00),
		new Product(3, "Tablet", 400.00)
	);

	@Nullable
	public Product findProductById(int id) {
		return products.stream()
			.filter(product -> product.id() == id)
			.findFirst()
			.orElse(null);
	}
}
