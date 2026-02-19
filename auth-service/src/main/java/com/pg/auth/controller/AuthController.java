package com.pg.auth.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pg.auth.dto.LoginRequest;
import com.pg.auth.entity.User;
import com.pg.auth.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private AuthService authService;
	
	@PostMapping("/register")
	public User register(@RequestBody User user) {
		
		return authService.register(user);
	}
	
	@PostMapping("/login")
	public Map<String,String> login(@RequestBody LoginRequest request) {
		
		return authService.login(request.getEmail(), request.getPassword());
	}
	
	@GetMapping("/test")
	public String test() {
	    return "JWT is working!";
	}

}
