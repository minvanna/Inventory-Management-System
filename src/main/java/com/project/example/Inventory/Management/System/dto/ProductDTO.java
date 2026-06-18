package com.project.example.Inventory.Management.System.dto;



import lombok.Data;

@Data
public class ProductDTO {
	private String productName;
	private String description;
	private Double unitPrice;
	private Integer quantityInStock;
	private Integer minStockLevel;
	private Long supplierId;

}
