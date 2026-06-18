package com.project.example.Inventory.Management.System.service.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.example.Inventory.Management.System.dto.ProductDTO;
import com.project.example.Inventory.Management.System.entity.Product;
import com.project.example.Inventory.Management.System.entity.Suppliers;
import com.project.example.Inventory.Management.System.repository.ProductRepository;
import com.project.example.Inventory.Management.System.repository.SuppliersRepository;
import com.project.example.Inventory.Management.System.service.ProductService;
@Service
public class ProductServiceImpl implements ProductService{
	@Autowired
	private ProductRepository Prepo;
	@Autowired
	private SuppliersRepository Supplier;

	@Override
	public Product add(ProductDTO dto) {
		// TODO Auto-generated method stub
		
		
		Suppliers suppliers = Supplier.findById(dto.getSupplierId()).orElseThrow(()->new RuntimeException("Suppliers Not Found"));
		Product st = new Product();
		st.setProductName(dto.getProductName());
		st.setDescription(dto.getDescription());
		st.setUnitPrice(dto.getUnitPrice());
		st.setQuantityInStock(dto.getQuantityInStock());
		st.setMinStockLevel(dto.getMinStockLevel());
		st.setSuppliers(suppliers);
		return Prepo.save(st);
	}

	@Override
	public String remove(Long productId) {
		// TODO Auto-generated method stub
		Product product = Prepo.findById(productId).orElseThrow(()->new RuntimeException("Product Not Found"));
		Prepo.delete(product);
		return "Product Clear Scuessfulys";
		
	}

	@Override
	public boolean CheckLowStock(Long productId) {
		// TODO Auto-generated method stub
		Product product = Prepo.findById(productId).orElseThrow(()->new RuntimeException("Product Not Found"));
		return product.getQuantityInStock()<=product.getMinStockLevel();
	}

	@Override
	public List<Product> getAll() {
		// TODO Auto-generated method stub
		return Prepo.findAll();
	}
	

}
