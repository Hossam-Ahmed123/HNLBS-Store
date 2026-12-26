package com.hanlbs.app.config;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.hanlbs.app.service.JwtCustomerDetailsService;
import com.hanlbs.app.service.JwtUserDetailsService;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class JwtRequestFilter extends OncePerRequestFilter {
	@Autowired
	private JwtUserDetailsService jwtUserDetailsService;
	@Autowired
	private JwtCustomerDetailsService jwtCustomerDetailsService;
	private static final Logger logger = LoggerFactory.getLogger(JwtRequestFilter.class);

	@Autowired
	private JwtUtil jwtUtil;

	@Override
	protected void doFilterInternal(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse,
			FilterChain filterChain) {
		final String requestTokenHeader = httpServletRequest.getHeader("Authorization");
		String username = null;
		String jwtToken = null;

		if (requestTokenHeader != null) {
			jwtToken = requestTokenHeader;

			try {
				username = jwtUtil.getUsernameFromToken(jwtToken);
			} catch (IllegalArgumentException e) {
				System.out.println("Unable to get JWT token.");
			} catch (ExpiredJwtException e) {
				System.out.println("JWT token has expired.");
			} catch (JwtException e) {
				logger.warn("Invalid JWT token");
			}
		} else {
			logger.warn("JWT token Error");
		}

		if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
			UserDetails userDetails = loadUser(jwtToken, username);

			if (userDetails != null && jwtUtil.validateToken(jwtToken, userDetails)) {
				UsernamePasswordAuthenticationToken uPAuthToken = new UsernamePasswordAuthenticationToken(userDetails,
						null, userDetails.getAuthorities());

				uPAuthToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(httpServletRequest));
				SecurityContextHolder.getContext().setAuthentication(uPAuthToken);
			}
		}

		try {
			filterChain.doFilter(httpServletRequest, httpServletResponse);
		} catch (IOException e) {
			logger.error("IOException ", e);
		} catch (ServletException e) {
			logger.error("ServletException  ", e);

		}
	}

	// Customer tokens are looked up only among customers, so they can never get admin rights
	private UserDetails loadUser(String jwtToken, String username) {
		try {
			return jwtUtil.isCustomerToken(jwtToken) ? jwtCustomerDetailsService.loadUserByUsername(username)
					: jwtUserDetailsService.loadUserByUsername(username);
		} catch (UsernameNotFoundException e) {
			logger.warn("Token user no longer exists");
			return null;
		}
	}
}
