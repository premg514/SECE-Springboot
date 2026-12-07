package com.ecom.www.security;

import java.io.IOException;
import java.time.Duration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// limits how many requests one IP address can send in one minute (counts are kept in Redis)
@Component
public class RateLimitFilter extends OncePerRequestFilter {

	@Autowired
	StringRedisTemplate redis;

	// max requests per minute for normal APIs
	private static final int MAX_REQUESTS = 50;

	// max requests per minute for login/register (small, to stop password guessing)
	private static final int MAX_AUTH_REQUESTS = 5;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		// /auth/** urls get the smaller limit
		boolean isAuth = request.getRequestURI().startsWith("/auth");
		int limit = isAuth ? MAX_AUTH_REQUESTS : MAX_REQUESTS;

		// one counter per IP, e.g. "rate:auth:127.0.0.1"
		String key = "rate:" + (isAuth ? "auth:" : "api:") + request.getRemoteAddr();

		Long count = null;
		try {
			// add 1 to the counter (Redis starts it at 1 if it does not exist)
			count = redis.opsForValue().increment(key);
			// first request -> delete the counter after 1 minute so a new minute starts from 0
			if (count != null && count == 1) {
				redis.expire(key, Duration.ofMinutes(1));
			}
		} catch (Exception e) {
			// Redis is down -> skip the limit instead of blocking every user
		}

		// limit crossed -> stop here with 429 Too Many Requests
		if (count != null && count > limit) {
			response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
			response.getWriter().write("too many requests, try again after 1 minute");
			return;
		}

		// under the limit -> continue to the next filter / controller
		filterChain.doFilter(request, response);
	}

}
