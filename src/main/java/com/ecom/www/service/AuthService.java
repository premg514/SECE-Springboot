package com.ecom.www.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ecom.www.model.User;
import com.ecom.www.model.LoginResponse;
import com.ecom.www.repository.UserRepository;
import com.ecom.www.security.JwtService;

@Service
public class AuthService {

	@Autowired
	UserRepository repo;

	@Autowired
	PasswordEncoder passwordEncoder;

	@Autowired
	JwtService jwtService;

	// register both USER and ADMIN with one api, role comes from the frontend
	public String register(User user) {
		if (repo.findByEmail(user.getEmail()) != null) {
			return "email already exists";
		}

		// role not sent -> USER, "admin" / "Admin" -> ADMIN
		String role = user.getRole() == null ? "USER" : user.getRole().trim().toUpperCase();
		if (!role.equals("USER") && !role.equals("ADMIN")) {
			return "role must be USER or ADMIN";
		}

		// encrypt the password before saving
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		user.setRole(role);
		repo.save(user);
		return role.toLowerCase() + " registered";
	}

	// check email and password, and return a JWT token if they are correct
	public LoginResponse login(User user) {
		User dbUser = repo.findByEmail(user.getEmail());
		if (dbUser == null || !passwordEncoder.matches(user.getPassword(), dbUser.getPassword())) {
			return null;
		}
		String token = jwtService.generateToken(dbUser.getEmail(), dbUser.getRole());
		return new LoginResponse(token, dbUser.getRole());
	}

}
