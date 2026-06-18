package com.janampa.ms_lib_gateway.filter;

import com.janampa.ms_lib_gateway.config.JwtUtil;
import io.jsonwebtoken.Claims;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;

@Component
public class JwtAuthenticationFilter extends AbstractGatewayFilterFactory<JwtAuthenticationFilter.Config> {

    private final JwtUtil jwtUtil;

    public JwtAuthenticationFilter(JwtUtil jwtUtil) {
        super(Config.class);
        this.jwtUtil = jwtUtil;
    }

    public static class Config {
        // Clase requerida por la factoría
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            ServerHttpRequest request = exchange.getRequest();
            String path = request.getPath().toString();

            // 🟢 EXCLUSIÓN: Permitir siempre el login y registro sin token
            if (path.contains("/api/auth/login") || path.contains("/api/users")) {
                return chain.filter(exchange);
            }

            // 1. Validar si viene el header
            if (!request.getHeaders().containsKey(HttpHeaders.AUTHORIZATION)) {
                return onError(exchange, "Acceso denegado: Falta el Token.", HttpStatus.UNAUTHORIZED);
            }

            String authHeader = request.getHeaders().getOrEmpty(HttpHeaders.AUTHORIZATION).get(0);

            // 2. Validar formato
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return onError(exchange, "Formato de token inválido.", HttpStatus.UNAUTHORIZED);
            }

            String token = authHeader.substring(7);

            // 3. Validar firma y expiración
            if (!jwtUtil.validateToken(token)) {
                return onError(exchange, "Token inválido o expirado.", HttpStatus.UNAUTHORIZED);
            }

            // 4. Validar ROLES
            Claims claims = jwtUtil.getClaims(token);
            String role = claims.get("role", String.class);
            String method = request.getMethod().name();

            if ((method.equals("POST") || method.equals("PUT") || method.equals("DELETE"))
                    && !"ROLE_ADMIN".equalsIgnoreCase(role)) {
                return onError(exchange, "Permiso denegado: Se requiere rol ADMINISTRADOR.", HttpStatus.FORBIDDEN);
            }

            // 5. Mutar la petición: DEFINICIÓN CORRECTA FUERA DE BLOQUES IF
            ServerHttpRequest mutatedRequest = request.mutate()
                    .header("X-User-Username", claims.getSubject())
                    .header("X-User-Role", role)
                    .build();

            return chain.filter(exchange.mutate().request(mutatedRequest).build());
        };
    }

    private Mono<Void> onError(ServerWebExchange exchange, String message, HttpStatus status) {
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(status);
        response.getHeaders().setContentType(MediaType.APPLICATION_JSON);

        String jsonBody = String.format(
                "{\"timestamp\": \"%s\", \"status\": %d, \"error\": \"%s\", \"message\": \"%s\"}",
                java.time.Instant.now().toString(),
                status.value(),
                status.getReasonPhrase(),
                message);

        DataBuffer buffer = response.bufferFactory().wrap(jsonBody.getBytes(StandardCharsets.UTF_8));
        return response.writeWith(Mono.just(buffer));
    }
}