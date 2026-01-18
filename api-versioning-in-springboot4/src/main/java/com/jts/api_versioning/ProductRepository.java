package com.jts.api_versioning;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import jakarta.annotation.PostConstruct;

@Repository
public class ProductRepository {
	
	private List<Product> products = new ArrayList<>();
	
	public List<Product> findAll() {
		return products;
	}

	public Product findById(Integer id) {
		return products.stream().filter(u -> u.id().equals(id)).findFirst().orElse(null);
	}
	
	@PostConstruct
	private void init() {
		products = List.of(
				new Product(1, "Laptop", "A high-performance laptop", 1200.00),
				new Product(2, "Smartphone", "A latest model smartphone", 800.00),
				new Product(3, "Headphones", "Noise-cancelling headphones", 150.00));
	}

}
