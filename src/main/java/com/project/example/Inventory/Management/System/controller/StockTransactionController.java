package com.project.example.Inventory.Management.System.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.example.Inventory.Management.System.dto.StockTransactionDTO;
import com.project.example.Inventory.Management.System.entity.StockTransaction;
import com.project.example.Inventory.Management.System.service.StockTransactionService;

@RestController
@RequestMapping("stockcontrollers")
public class StockTransactionController {
	@Autowired
	private StockTransactionService stockservice;
	@PostMapping("/stockadd")
	public StockTransaction add(@RequestBody StockTransactionDTO dto) {
		return stockservice.add(dto);
		
	}
	@GetMapping
	public List<StockTransaction> getAll(){
		return stockservice.getAll();
		
	}
	@GetMapping("/getdata/{id}")
	public StockTransaction getById(@PathVariable Long id) {
		return stockservice.getById(id);
		
	}

}
