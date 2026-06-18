package com.project.example.Inventory.Management.System.service.serviceImpl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.example.Inventory.Management.System.dto.StockTransactionDTO;
import com.project.example.Inventory.Management.System.entity.Product;
import com.project.example.Inventory.Management.System.entity.StockTransaction;
import com.project.example.Inventory.Management.System.repository.ProductRepository;
import com.project.example.Inventory.Management.System.repository.StockTransactionRepo;
import com.project.example.Inventory.Management.System.service.StockTransactionService;
@Service
public class StockTransactionImpl implements StockTransactionService{
	@Autowired
	private StockTransactionRepo StockRepo;
	@Autowired
	private ProductRepository Prepo;
	
	@Override
	public StockTransaction add(StockTransactionDTO dto) {

	    Product product = Prepo.findById(dto.getProductId())
	            .orElseThrow(() -> new RuntimeException("Product Not Found"));

	    
	    if ("IMPORT".equalsIgnoreCase(dto.getTransactionType())) {
	        product.setQuantityInStock(
	                product.getQuantityInStock() + dto.getQuantity());
	    }

	    if ("EXPORT".equalsIgnoreCase(dto.getTransactionType())) {
	        product.setQuantityInStock(
	                product.getQuantityInStock() - dto.getQuantity());
	    }

	    Prepo.save(product); 

	    StockTransaction sf = new StockTransaction();
	    sf.setTransactionDate(LocalDateTime.now());
	    sf.setTransactionType(dto.getTransactionType());
	    sf.setQuantity(dto.getQuantity());
	    sf.setNote(dto.getNote());
	    sf.setProduct(product);

	    return StockRepo.save(sf);
	}

	@Override
	public List<StockTransaction> getAll() {
		// TODO Auto-generated method stub
		return StockRepo.findAll();
	}

	@Override
	public StockTransaction getById(Long Id) {
		// TODO Auto-generated method stub
		return StockRepo.findById(Id).orElseThrow(()->new RuntimeException("Find By Id"));
	}

}
