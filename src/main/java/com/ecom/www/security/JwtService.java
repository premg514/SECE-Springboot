package com.ecom.www.security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

// creates and reads JWT tokens
// all JWT settings are written here (nothing is taken from application.properties)
@Service
public class JwtService {

	// secret key used to sign the token (must be at least 32 characters for HS256)
	private static final String SECRET = "ZrxcHJ7FQfRZvgRdo4IE5Bi4Y674eMpF3Snj1Q02OWTAbzyJ";

	// token validity -> 1 day = 24 * 60 * 60 * 1000 milliseconds
	private static final long EXPIRATION_TIME = 86400000;

	private SecretKey getKey() {
		return Keys.hmacShaKeyFor(SECRET.getBytes());
	}

	
	
	
	
	
	// create a token that stores the email and role
	public String generateToken(String email, String role) {
		return Jwts.builder()
				.subject(email)
				.claim("role", role)
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
				.signWith(getKey())
				.compact();
	}

	
	
	
	
	
	
	
	// read the data from the token
	// throws an exception if the token is invalid or expired
	public Claims getClaims(String token) {
		return Jwts.parser()
				.verifyWith(getKey())
				.build()
				.parseSignedClaims(token)
				.getPayload();
	}

}
