package com.productservice.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
public class ProductController {
 
	private 
	
	@GetMapping("/productServeice")
	public String getMethodName(@RequestParam String param) {
		return new String();
	}
	

	
	
}
