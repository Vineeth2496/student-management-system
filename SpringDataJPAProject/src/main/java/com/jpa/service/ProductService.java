package com.jpa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jpa.model.Product;
import com.jpa.repository.ProductRepository;

@Service
public class ProductService {
	@Autowired
	private ProductRepository productRepository;
	
	public Product saveProduct(Product product) {
	   Product savedProduct	= productRepository.save(product);
	   return savedProduct;
	}
	
	public List<Product> getAllProducts(){
		List<Product> allProduct= productRepository.findAll();
		return allProduct;
	}
	
	
	public Optional<Product>  getProductById(Long productId) {
		Optional<Product>  existingProduct=productRepository.findById(productId);
		return existingProduct;
	}
	public Product updateProductById(Long productId, Product updatedProduct) {
		return productRepository.findById(productId)
				.map(existing -> {
					existing.setProductName(updatedProduct.getProductName());
					existing.setProductDesc(updatedProduct.getProductDesc());
					existing.setProductCost(updatedProduct.getProductCost());
					
					return productRepository.save(existing);		
				})
				.orElseThrow( () -> new RuntimeException("Product Not Found with id:"+productId));				
	}

	public void deleteProductById(Long productId) {
		if(!productRepository.existsById(productId)) {
			throw new RuntimeException("Product Not Found with id"+productId);
		}
		productRepository.deleteById(productId);
		
	}

	
}
