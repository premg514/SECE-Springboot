package com.ecom.www;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.security.autoconfigure.UserDetailsServiceAutoConfiguration;

// exclude = stop Spring from creating its default user with a random password
// (we use our own users from the database with JWT, so we don't need it)
@SpringBootApplication(exclude = UserDetailsServiceAutoConfiguration.class)
public class SeceEcommerceApplication {

	public static void main(String[] args) {
		SpringApplication.run(SeceEcommerceApplication.class, args);
	}

}
