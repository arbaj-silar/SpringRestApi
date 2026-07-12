package com.example.demo.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;
  
import com.example.demo.Product;

@Service
public class ProductService {
 
	List<Product> products = new ArrayList<Product>((Arrays
			.asList(new Product(101, "iPhone", 5000),
					new Product(102, "Samsung", 4020))));
	
	public List<Product> getProduct() {
		return products;
	}

	public Product getProductById(int prodId) {
		
		return products.stream()
				.filter(p -> p.getProdId() == prodId)
				.findFirst().orElse(new Product(100, "No item", 0));
	}
	
	public void addProduct(Product prod) {
		products.add(prod);
	}

	public void updateProduct(Product prod) {
		int idx = 0;
		for(int i=0; i<products.size(); i++) {
			if(products.get(i).getProdId() == prod.getProdId()) {
				idx = i;
			}
		}
		
		products.set(idx, prod);
	}

	public void deleteProduct(int prodId) {
		int idx = 0;
		for(int i=0; i<products.size(); i++) {
			if(products.get(i).getProdId() == prodId) {
				idx = i;
			}
		}
		
		products.remove(idx);
	}
}
