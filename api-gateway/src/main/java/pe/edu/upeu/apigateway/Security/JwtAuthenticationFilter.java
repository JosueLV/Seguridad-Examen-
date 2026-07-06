package pe.edu.upeu.apigateway.Security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;

@Component
public class JwtAuthenticationFilter implements GlobalFilter, Ordered {

    private static final String SECRET = "clavesecretasupersegura321upeu2026";

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String path = exchange.getRequest().getURI().getPath();

        // Rutas públicas: pasan sin token
        if (path.contains("/auth/")) {
            return chain.filter(exchange);
        }

        // Obtener token del header
        String auth = exchange.getRequest().getHeaders().getFirst("Authorization");

        // Sin token o formato incorrecto
        if (auth == null || !auth.startsWith("Bearer ")) {
            return onError(exchange, "Acceso denegado: Token no proporcionado o formato inválido.", HttpStatus.UNAUTHORIZED);
        }

        // Validar token
        try {
            Jwts.parser()
                    .verifyWith(Keys.hmacShaKeyFor(SECRET.getBytes()))
                    .build()
                    .parseSignedClaims(auth.substring(7));
            return chain.filter(exchange); // Token válido → pasa
        } catch (Exception e) {
            return onError(exchange, "Acceso denegado: El token es inválido o ha expirado.", HttpStatus.UNAUTHORIZED);
        }
    }

    // Método para devolver un mensaje JSON personalizado
    private Mono<Void> onError(ServerWebExchange exchange, String err, HttpStatus httpStatus) {
        exchange.getResponse().setStatusCode(httpStatus);
        exchange.getResponse().getHeaders().setContentType(MediaType.APPLICATION_JSON);

        String errorResponse = "{\"mensaje\": \"" + err + "\", \"status\": " + httpStatus.value() + "}";

        byte[] bytes = errorResponse.getBytes(StandardCharsets.UTF_8);
        DataBuffer buffer = exchange.getResponse().bufferFactory().wrap(bytes);

        return exchange.getResponse().writeWith(Mono.just(buffer));
    }

    @Override
    public int getOrder() { return -1; }
}