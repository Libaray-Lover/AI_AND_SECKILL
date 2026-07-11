package com.seckill.common.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

/** JWT 工具类（Gateway + user-service 共用） */
public class JwtUtil {
    private static final String SECRET = "seckill-jwt-secret-key-2026-must-be-at-least-256-bits";
    private static final SecretKey KEY = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
    private static final long EXPIRE = 24 * 60 * 60 * 1000; // 24h

    /** 签发 JWT */
    public static String create(Long userId, String username) {
        return Jwts.builder()
            .subject(userId.toString())
            .claim("username", username)
            .issuedAt(new Date())
            .expiration(new Date(System.currentTimeMillis() + EXPIRE))
            .signWith(KEY)
            .compact();
    }

    /** 解析 token，返回 userId */
    public static Long parseUserId(String token) {
        try {
            String sub = Jwts.parser().verifyWith(KEY).build()
                .parseSignedClaims(token).getPayload().getSubject();
            return Long.parseLong(sub);
        } catch (Exception e) {
            return null;
        }
    }

    /** 校验 token 是否有效 */
    public static boolean validate(String token) {
        return parseUserId(token) != null;
    }

    private JwtUtil() {}
}
