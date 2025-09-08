package com.zerowasteconnect.fooddonation.security;

import com.zerowasteconnect.fooddonation.model.UserPrincipal;
import com.zerowasteconnect.fooddonation.model.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        String token = jwtUtil.resolveToken(request);
        System.out.println("JWT Token from request: " + token);

        if (token != null) {
            String email = jwtUtil.extractEmail(token);
            String role = jwtUtil.extractRole(token);

            System.out.println("Extracted email: " + email);
            System.out.println("Extracted role: " + role);

            if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                UserDetails userDetails = userDetailsService.loadUserByUsername(email);

                System.out.println("Loaded user details: " + userDetails);
                if (userDetails instanceof UserPrincipal principal) {
                    Users user = principal.getUser();
                    System.out.println("User enabled: " + user.isEnabled());
                    System.out.println("User authorities: " + userDetails.getAuthorities());

                    if (jwtUtil.validateToken(token, user) && user.isEnabled()) {
                        List<SimpleGrantedAuthority> authorities = List.of(
                                new SimpleGrantedAuthority(role) // use role as-is
                        );

                        UsernamePasswordAuthenticationToken auth =
                                new UsernamePasswordAuthenticationToken(userDetails, null, authorities);
                        SecurityContextHolder.getContext().setAuthentication(auth);

                        System.out.println("Authentication set in SecurityContext");
                    }
                }
            }
        }

        filterChain.doFilter(request, response);
    }


}
