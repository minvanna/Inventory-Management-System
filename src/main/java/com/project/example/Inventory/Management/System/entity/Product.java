package com.project.example.Inventory.Management.System.entity;





import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "products")
public class Product {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long productId;
	private String productName;
	private String description;
	private Double unitPrice;
	private Integer quantityInStock;
	private Integer minStockLevel;
	@ManyToOne
	@JoinColumn(name = "supplier_id")
	@JsonBackReference
	private Suppliers suppliers;

}
