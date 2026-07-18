package com.jpa.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jpa.model.Product;
import com.jpa.repository.ProductRepository;
import com.jpa.service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class ProductController {
	@Autowired
	private ProductService productService;
	// http://localhost:8080/api/save
	@PostMapping("/save")
	public Product saveProduct(@Valid @RequestBody Product product) {
		return productService.saveProduct(product);
	}
	@GetMapping("/getall")
	public ResponseEntity<List<Product>> getAllProducts(){
		List<Product> allProducts= productService.getAllProducts();
		return new ResponseEntity<List<Product>>(allProducts, HttpStatus.OK);
	}
	
	@GetMapping("get/{productId}")
	public ResponseEntity<Product> getProductById(@PathVariable Long productId){
		return productService.getProductById(productId)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());	
	}
	@PutMapping("update/{productId}")
	public ResponseEntity<Product> updateProductById(@PathVariable Long productId,
						@Valid @RequestBody Product updateProduct){
		try {
			return ResponseEntity.ok(productService.updateProductById(productId, updateProduct));
		}catch (RuntimeException e) {
			return ResponseEntity.notFound().build();
		}
	}
	@DeleteMapping("delete/{productId}")
	public ResponseEntity<String> deleteById(@PathVariable Long productId){
		try {
			productService.deleteProductById(productId);
			return ResponseEntity.ok("Product Deleted Successfully");
		} catch (RuntimeException e) {
			return ResponseEntity.notFound().build();
		}
	}

}
