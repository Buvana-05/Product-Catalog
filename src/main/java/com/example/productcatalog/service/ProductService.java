package com.example.productcatalog.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.productcatalog.model.Product;
import com.example.productcatalog.model.ProductCategory;

@Service
public class ProductService {
	private final List<Product> productsList = new ArrayList<>();

	private Map<ProductCategory, Integer> categoryCounters = new HashMap<>();

	public Product addProduct(Product product) {
		validateProduct(product);

		ProductCategory category = product.getCategory();

		int nextCount;

		if (categoryCounters.containsKey(category)) {
			nextCount = categoryCounters.get(category) + 1;
		} else {
			nextCount = 1;
		}

		categoryCounters.put(category, nextCount);

		String generatedId = generateId(category, nextCount);
		product.setId(generatedId);

		productsList.add(product);
		return product;
	}

	private String generateId(ProductCategory category, int count) {

		switch (category) {
		case DRESSES:
			return "DRS" + count;
		case ELECTRONICS:
			return "ELC" + count;
		case HOME_APPLIANCES:
			return "HAP" + count;
		default:
			throw new IllegalArgumentException("Unknown category");
		}
	}

	private void validateProduct(Product product) {

		// Name validation
		String name = product.getName();

		if (name == null || name.trim().isEmpty()) {
			throw new RuntimeException("Product name is required");
		}

		for (char ch : name.toCharArray()) {
			if (Character.isDigit(ch)) {
				throw new RuntimeException("Product name must not contain numbers");
			}
		}

		// Price validation
		Double price = product.getPrice();

		if (price == null) {
			throw new RuntimeException("Price is required");
		}

		if (price <= 0) {
			throw new RuntimeException("Price must be greater than 0");
		}
	}

	public Product getById(String id) {
	    for (Product product : productsList) {
	        if (product.getId().equals(id)) {
	            return product;
	        }
	    }
	    return null; 
	}
}