package com.ecom.www.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ecom.www.model.User;
import com.ecom.www.service.AuthService;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

	@Autowired
	AuthService authService;

	// one api to register both USER and ADMIN, no token needed
	// body: {"email":"prem@gmail.com", "password":"1234", "role":"ADMIN"}
	// role can be "USER" or "ADMIN" (if not sent, USER is used)
	@PostMapping("/auth/register")
	public String register(@RequestBody User user) {
		return authService.register(user);
	}

	// anyone can login, returns a JWT token
	// body: {"email":"prem@gmail.com", "password":"1234"}
	@PostMapping("/auth/login")
	public String login(@RequestBody User user) {
		return authService.login(user);
	}

}
