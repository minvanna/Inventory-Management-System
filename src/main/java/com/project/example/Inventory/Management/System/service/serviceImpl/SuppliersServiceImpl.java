package com.project.example.Inventory.Management.System.service.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.example.Inventory.Management.System.entity.Suppliers;
import com.project.example.Inventory.Management.System.repository.SuppliersRepository;
import com.project.example.Inventory.Management.System.service.SuppliersService;
@Service
public class SuppliersServiceImpl implements SuppliersService{
	@Autowired
	private SuppliersRepository Surepo;

	@Override
	public List<Suppliers> getAll() {
		// TODO Auto-generated method stub
		return Surepo.findAll();
	}

	@Override
	public Suppliers getById(Long id) {
		// TODO Auto-generated method stub
		return Surepo.findById(id).orElseThrow(()->new RuntimeException("Please Check Your Id Again"));
	}

	@Override
	public Suppliers create(Suppliers Sup) {
		// TODO Auto-generated method stub
		return Surepo.save(Sup);
	}

	@Override
	public Suppliers Update(Long id, Suppliers Sup) {
		// TODO Auto-generated method stub
		Suppliers Supp = getById(id);
		Supp.setSupplierName(Sup.getSupplierName());
		Supp.setPhone(Sup.getPhone());
		Supp.setEmail(Sup.getEmail());
		Supp.setAddress(Sup.getAddress());
		return Surepo.save(Supp);
	}

	@Override
	public String delete(Long id) {
		// TODO Auto-generated method stub
		Surepo.deleteById(id);
		return "Delete Scuessfuly";
		
	}

}
