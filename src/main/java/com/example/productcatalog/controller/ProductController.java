package com.example.productcatalog.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.productcatalog.model.Product;
import com.example.productcatalog.model.ProductCategory;
import com.example.productcatalog.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {
	private ProductService productService;

	public ProductController(ProductService productService) {
		this.productService = productService;
	}

	@PostMapping("/add")
	@ResponseStatus(HttpStatus.CREATED)
	public String addProduct(@RequestBody Product product) {
		Product savedProduct = productService.addProduct(product);

	    return "Product created successfully with ID: " + savedProduct.getId();
	}

	@GetMapping("/{id}")
	public Product getProductById(@PathVariable String id) {
	    Product product = productService.getById(id);

	    if (product == null) {
	        throw new RuntimeException("Product not found");
	    }
	    return product;
	}
}