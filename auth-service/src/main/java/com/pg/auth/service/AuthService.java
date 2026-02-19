package com.pg.auth.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.pg.auth.entity.User;
import com.pg.auth.repository.UserRepository;
import com.pg.auth.security.JwtUtil;

@Service
public class AuthService {

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;


	public User register(User user) {
		
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		
		return userRepository.save(user);
	}

	public Map<String, String> login(String email, String password) {

	    User user = userRepository.findByEmail(email);

	    if (user == null) {
	        throw new RuntimeException("User not found");
	    }

	    // Proper BCrypt comparison
	    if (!passwordEncoder.matches(password, user.getPassword())) {
	        throw new RuntimeException("Invalid password");
	    }

	    String token = jwtUtil.generateToken(user.getEmail(), user.getRole());


	    Map<String, String> response = new HashMap<>();
	    response.put("token", token);

	    return response;
	}

}
