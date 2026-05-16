package com.student.secure_srms.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
     String authHeader = request.getHeader("Authorization");
     String token = null;
     String username = null;

     if(authHeader!=null && !authHeader.isEmpty())
     {
         token = authHeader.substring(7);
         if(!token.isEmpty())
         {
             username = jwtUtil.extractUsername(token);

             if(jwtUtil.validateToken(token))
             {
                 String role = jwtUtil.extractRole(token);

                 List<SimpleGrantedAuthority> authorities = List.of(new SimpleGrantedAuthority(role));


                 UserDetails userDetails = userDetailsService.loadUserByUsername(username);
                 UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                         userDetails,
                         null,
                         authorities
                 );

                 SecurityContextHolder
                         .getContext()
                         .setAuthentication(authToken);
             }
         }
     }


     doFilter(request,response,filterChain);
    }
}
