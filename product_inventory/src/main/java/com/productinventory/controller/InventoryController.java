package com.productinventory.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.productinventory.entity.Inventory;

@RestController
public class InventoryController {
	
	@GetMapping("/products")
	public Inventory getProduct() {
		
		Inventory p = new Inventory(1l, 50, "Hyderabad");
		
		return p;
	}

}
