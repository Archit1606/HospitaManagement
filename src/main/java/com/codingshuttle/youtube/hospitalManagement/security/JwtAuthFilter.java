package com.codingshuttle.youtube.hospitalManagement.security;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.codingshuttle.youtube.hospitalManagement.entity.User;
import com.codingshuttle.youtube.hospitalManagement.repository.UserRepository;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
@Component
@Slf4j
@RequiredArgsConstructor

public class JwtAuthFilter extends OncePerRequestFilter{
	 private static final Logger log = LoggerFactory.getLogger(JwtAuthFilter.class);
	private final UserRepository userRepository;
	
	private final AuthUtil authUtil;

	public JwtAuthFilter(UserRepository userRepository, AuthUtil authUtil) {
		super();
		this.userRepository = userRepository;
		this.authUtil = authUtil;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
				log.info("incoming request:{}",request.getRequestURI());
				final String requestTokenHeader =request.getHeader("Authorization");
				if(requestTokenHeader==null || !requestTokenHeader.startsWith("Bearer")) {
					filterChain.doFilter(request, response);
					return ;
				}
		String token=requestTokenHeader.split("Bearer")[1];
		String username=authUtil.getUsernameFromToken(token);
		if(username!=null && SecurityContextHolder.getContext().getAuthentication()==null) {
			User user =userRepository.findByUsername(username).orElseThrow();
			UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken =new UsernamePasswordAuthenticationToken(user,null,user.getAuthorities());
		SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
		}
		filterChain.doFilter(request, response);
	}

}
