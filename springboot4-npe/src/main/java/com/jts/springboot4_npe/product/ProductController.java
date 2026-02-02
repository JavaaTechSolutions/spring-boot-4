package com.jts.springboot4_npe.product;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

	private final ProductService productService;

	public ProductController(ProductService productService) {
		this.productService = productService;
	}

	@GetMapping("/products/{id}")
	public Product getProductById(@PathVariable int id) {
		Product p = productService.findProductById(id);

		if (p != null) {
			System.out.println(p.name());
		} else {
			p = new Product(1, "", 1.0);
		}

		
		
		return p;
	}

}
