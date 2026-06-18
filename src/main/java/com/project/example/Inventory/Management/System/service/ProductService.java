package com.project.example.Inventory.Management.System.service;



import java.util.List;

import com.project.example.Inventory.Management.System.dto.ProductDTO;
import com.project.example.Inventory.Management.System.entity.Product;

public interface ProductService {
	Product add(ProductDTO dto);
	String remove(Long productId);
	public boolean CheckLowStock(Long productId);
	List<Product> getAll();

}
