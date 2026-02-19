package com.productinventory.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Inventory {

	private Long productId;
	private Integer availableQuantity;
	private String warehouseLocation;
	
	

}
