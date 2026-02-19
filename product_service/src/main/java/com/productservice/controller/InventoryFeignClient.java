package com.productservice.controller;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "product_inventory")
public interface InventoryFeignClient {

	@GetMapping("/products")
	
	
}
