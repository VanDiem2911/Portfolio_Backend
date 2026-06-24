package com.portfolio.backend.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Value("${admin.token}")
    private String adminToken;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // Allow preflight requests (OPTIONS)
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        String path = request.getRequestURI();

        // Allow public read (GET) actions for properties and blog posts
        if ("GET".equalsIgnoreCase(request.getMethod())) {
            if (path.startsWith("/api/properties") || path.startsWith("/api/posts")) {
                return true;
            }
        }

        // Allow public submission (POST) for contact/consultation leads
        if ("POST".equalsIgnoreCase(request.getMethod()) && path.startsWith("/api/leads")) {
            return true;
        }

        // Validate authorization header for protected actions
        String authHeader = request.getHeader("Authorization");
        String expectedToken = "Bearer " + adminToken;

        if (authHeader != null && authHeader.equals(expectedToken)) {
            return true;
        }

        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write("{\"error\": \"Unauthorized: Invalid or missing admin token\"}");
        return false;
    }
}
