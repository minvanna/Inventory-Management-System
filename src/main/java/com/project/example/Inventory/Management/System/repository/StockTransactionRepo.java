package com.project.example.Inventory.Management.System.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.example.Inventory.Management.System.entity.StockTransaction;
@Repository
public interface StockTransactionRepo extends JpaRepository<StockTransaction, Long>{

}
