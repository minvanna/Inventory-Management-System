package com.project.example.Inventory.Management.System.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.example.Inventory.Management.System.dto.ProductDTO;
import com.project.example.Inventory.Management.System.entity.Product;
import com.project.example.Inventory.Management.System.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {
	@Autowired
	private ProductService Pservice;
	@PostMapping("/add")
	public Product add(@RequestBody ProductDTO dto) {
		return Pservice.add(dto);
		
	}
	@DeleteMapping("/delete/{productId}")
	public String remove(@PathVariable Long productId) {
		Pservice.remove(productId);
		return "Product Clear Scuessfulys";
		
	}
	@GetMapping("/check-low-stock/{productId}")
	public Boolean CheckLowStock(@PathVariable Long productId) {
		return Pservice.CheckLowStock(productId);
		
	}
	@GetMapping
	public List<Product> getAll(){
		return Pservice.getAll();
		
	}

}
