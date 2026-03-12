package com.tabish.staycrew.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tabish.staycrew.util.GlobalResponseBo;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;

import com.tabish.staycrew.util.ErrorBo;
import java.time.LocalDateTime;

@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    private final ObjectMapper mapper;

    public JwtAuthenticationEntryPoint(ObjectMapper mapper) {
        this.mapper = mapper;
    }

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response,
            AuthenticationException authException)
            throws IOException, ServletException {

        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);

        // Check if there is an exception in the request attribute (set by JwtFilter)
        Exception exception = (Exception) request.getAttribute("exception");
        String message = exception != null ? exception.getMessage() : authException.getMessage();

        ErrorBo errorBo = ErrorBo.builder()
                .statusCode(HttpStatus.UNAUTHORIZED.value())
                .errorCode("UNAUTHORIZED")
                .errorMessage(message)
                .path(request.getRequestURI())
                .timestamp(LocalDateTime.now())
                .build();

        GlobalResponseBo<Object> globalResponse = GlobalResponseBo.builder()
                .success(false)
                .statusCode(HttpStatus.UNAUTHORIZED.value())
                .message("Unauthorized: " + message)
                .data(null)
                .error(errorBo)
                .timestamp(LocalDateTime.now())
                .build();

        mapper.writeValue(response.getOutputStream(), globalResponse);
    }
}
