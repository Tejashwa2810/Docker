package com.example.dockertest.Configurations;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.crypto.SecretKey;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    String secretKeyEnv = System.getenv("SECRET_KEY");
    SecretKey secretKey = Keys.hmacShaKeyFor(secretKeyEnv.getBytes(StandardCharsets.UTF_8));

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);   // Check if Authorization is provided or not like this "Authorization: Bearer <jwt>"
            return;
        }

        String token = authHeader.substring(7);
        System.out.println("Token received: '" + token + "'");
        System.out.println("Length: " + token.length());
        try {
            Claims claims = Jwts.parser()  // We are getting the PayLoad here
                    .verifyWith(secretKey)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();

            String usertype = claims.get("UserType", String.class);
            System.out.println("Usertype from JWT: '" + usertype + "'");

            // Example: Only ADMIN can create items
            if (request.getRequestURI().contains("/create") && !"ADMIN".equals(usertype)) {
                response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                return;
            }

            request.setAttribute("usertype", usertype);
            filterChain.doFilter(request, response);
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        }
    }
}
