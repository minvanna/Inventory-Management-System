package com.project.example.Inventory.Management.System.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.example.Inventory.Management.System.entity.Suppliers;
import com.project.example.Inventory.Management.System.service.SuppliersService;

@RestController
@RequestMapping("/supplierscontroller")
public class SuppliersController {
	@Autowired
	private SuppliersService Suvices;
	@GetMapping
	public List<Suppliers> getAll(){
		return Suvices.getAll();
		
	}
	@GetMapping("/data/{id}")
	public Suppliers getById(@PathVariable Long id) {
		return Suvices.getById(id);
		
	}
	@PostMapping("/newupdate")
	public Suppliers create(@RequestBody Suppliers Sup) {
		return Suvices.create(Sup);
		
	}
	@PutMapping("/updatedata/{id}")
	public Suppliers update(@PathVariable Long id , @RequestBody Suppliers Sup) {
		return Suvices.Update(id, Sup);
		
	}
	@DeleteMapping("/delete/{id}")
	public String delete(@PathVariable Long id) {
		return Suvices.delete(id);
	}

}
