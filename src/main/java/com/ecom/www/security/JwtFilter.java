package com.ecom.www.security;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// runs before every request and checks the JWT token
@Component
public class JwtFilter extends OncePerRequestFilter {

	@Autowired
	JwtService jwtService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		// token comes in the header like this -> Authorization: Bearer <token>
		String header = request.getHeader("Authorization");

		if (header != null && header.startsWith("Bearer ")) {
			String token = header.substring(7);
			try {
				Claims claims = jwtService.getClaims(token);
				String email = claims.getSubject();
				String role = claims.get("role", String.class);

				// tell Spring Security who the user is and what role they have
				// "ROLE_" prefix is needed for hasRole() in SecurityConfig
				UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
						email, null, List.of(new SimpleGrantedAuthority("ROLE_" + role)));
				SecurityContextHolder.getContext().setAuthentication(auth);
			} catch (Exception e) {
				// invalid or expired token, user stays not logged in
			}
		}

		// continue to the next filter / controller
		filterChain.doFilter(request, response);
	}

}
