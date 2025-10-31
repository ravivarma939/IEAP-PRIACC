package controller.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Arrays;
import java.util.Date;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class JwtUtil {
    @Value("${security.jwt.secret:changeit_very_secret_key_replace_in_production}")
    private String secret;

    @Value("${security.jwt.expiration-ms:3600000}")
    private long expirationMs;

    private Key getSigningKey() { return Keys.hmacShaKeyFor(secret.getBytes()); }

    public boolean validateToken(String token) {
        try { Jwts.parserBuilder().setSigningKey(getSigningKey()).build().parseClaimsJws(token); return true; }
        catch (JwtException ex) { return false; }
    }

    public String getUsername(String token) { return Jwts.parserBuilder().setSigningKey(getSigningKey()).build().parseClaimsJws(token).getBody().getSubject(); }

    public Set<String> getRoles(String token) {
        var claims = Jwts.parserBuilder().setSigningKey(getSigningKey()).build().parseClaimsJws(token).getBody();
        Object r = claims.get("roles");
        if (r == null) return Set.of();
        if (r instanceof String) return Arrays.stream(((String)r).split(",")).map(String::trim).collect(Collectors.toSet());
        if (r instanceof java.util.List) return ((java.util.List<?>)r).stream().map(Object::toString).collect(Collectors.toSet());
        return Set.of();
    }
}
