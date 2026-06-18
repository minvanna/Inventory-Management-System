package com.project.example.Inventory.Management.System.service;

import java.util.List;

import com.project.example.Inventory.Management.System.entity.Suppliers;

public interface SuppliersService {
	List<Suppliers> getAll();
	public Suppliers getById(Long id);
	Suppliers create(Suppliers Sup);
	public Suppliers Update(Long id,Suppliers Sup);
	public String delete(Long id);

}
