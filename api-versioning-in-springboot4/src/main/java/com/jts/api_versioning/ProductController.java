package com.jts.api_versioning;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ProductController {

	private static final Logger log = LoggerFactory.getLogger(ProductController.class);

	private final ProductRepository productRepository;

	protected ProductController(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}

	// Using Path Segment
	@GetMapping(value = "/{version}/products", version = "1.0")
	public List<Product> findAllv1() {
		log.info("Finding all products - v1");
		return productRepository.findAll();
	}

	@GetMapping(value = "/{version}/products", version = "2.0")
	public List<Product> findAllv2() {
		log.info("Finding all products - v2");
		return productRepository.findAll();
	}
	
	//Using Request Header
	@GetMapping(value = "/products", version = "1.0")
	public List<Product> findAllHeaderV1() {
		log.info("Finding all products - v1");
		return productRepository.findAll();
	}
	
	@GetMapping(value = "/products", version = "2.0")
	public List<Product> findAllHeaderV2() {
		log.info("Finding all products - v2");
		return productRepository.findAll();
	}
	
	// Using Query Parameter
	@GetMapping(value = "/products", params = "version=1.0")
	public List<Product> findAllParamV1() {
		log.info("Finding all products - v1");
		return productRepository.findAll();
	}

	@GetMapping(value = "/products", params = "version=2.0")
	public List<Product> findAllParamV2() {
		log.info("Finding all products - v2");
		return productRepository.findAll();
	}
	
	// Using Media Type Parameter
	@GetMapping(value = "/products", version = "1.0", produces = "application/json;version=1.0")
	public List<Product> findAllMediaTypeV1() {
		log.info("Finding all products - v1");
		return productRepository.findAll();
	}

	@GetMapping(value = "/products", version = "2.0", produces = "application/json;version=2.0")
	public List<Product> findAllMediaTypeV2() {
		log.info("Finding all products - v2");
		return productRepository.findAll();
	}
	
}
