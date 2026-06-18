package com.project.example.Inventory.Management.System.service;

import java.util.List;

import com.project.example.Inventory.Management.System.dto.StockTransactionDTO;
import com.project.example.Inventory.Management.System.entity.StockTransaction;

public interface StockTransactionService {
	public StockTransaction add(StockTransactionDTO dto);
	List<StockTransaction> getAll();
	public StockTransaction getById(Long id);

}
