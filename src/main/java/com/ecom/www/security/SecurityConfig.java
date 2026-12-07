package com.ecom.www.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

	@Autowired
	JwtFilter jwtFilter;

	@Autowired
	RateLimitFilter rateLimitFilter;

	// all security rules are here
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
			// csrf is not needed for REST APIs
			.csrf(csrf -> csrf.disable())
			// use the @CrossOrigin settings on the controllers (React app on localhost:5173)
			.cors(Customizer.withDefaults())
			// no sessions, every request must send the token
			.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
			// who can access which URL
			.authorizeHttpRequests(auth -> auth
				// "/error" is open so that error messages (like 403) are shown correctly
				.requestMatchers("/auth/register", "/auth/login", "/error").permitAll()
				.requestMatchers(HttpMethod.GET, "/products/**").hasAnyRole("USER", "ADMIN")
				.requestMatchers(HttpMethod.POST, "/products/**").hasRole("ADMIN")
				.requestMatchers(HttpMethod.PUT, "/products/**").hasRole("ADMIN")
				.requestMatchers(HttpMethod.DELETE, "/products/**").hasRole("ADMIN")
				.anyRequest().authenticated()
			)
			// return 401 when there is no token or the token is invalid
			.exceptionHandling(ex -> ex.authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)))
			// check the request limit first (runs after CORS, so 429 responses still reach the React app)
			.addFilterBefore(rateLimitFilter, UsernamePasswordAuthenticationFilter.class)
			// check the JWT token before Spring's own login filter
			.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

		return http.build();
	}
	
	
	
	
	
	

	// used to encrypt passwords and to check them during login
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	
	
	
	
	
	

}
