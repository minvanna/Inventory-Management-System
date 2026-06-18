package com.project.example.Inventory.Management.System.dto;



import java.time.LocalDateTime;

import lombok.Data;

@Data
public class StockTransactionDTO {
	private LocalDateTime transactionDate;
	private String transactionType;
	private Integer quantity;
	private String note;
	private Long productId;

}
