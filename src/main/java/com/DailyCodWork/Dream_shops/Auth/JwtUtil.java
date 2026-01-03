package com.DailyCodWork.Dream_shops.Auth;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

import static java.lang.System.currentTimeMillis;

@Component
public class JwtUtil {

	private static final String SECRET = "9d6f2f4b8c3e5a7d1f9a0b6c2e4d8f09d6f2f4b8c9d6f2f4b8c3e5a7d1f9a0b6c2e4d8f0a9d6f2f4b8c3e5a7d1f9a0b6c2e4d8f0a3e5a7d1f9a0b6c2e4d8f0a9d6f2f4b8c3e5a7d1f9a0b6c2e4d8f0aa9d6f2f4b8c3e5a7d1f9a0b6c2e4d8f0a";

	private static final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());

	public static String generateToken(String userName) {
		return Jwts.builder()
			.setSubject(userName)
			.setIssuedAt(new Date())
			.setExpiration(new Date(currentTimeMillis() + 1000 * 60 * 6))
			.signWith(key, SignatureAlgorithm.HS256)
			.compact();
	}

	public static String extractUserName(String token) {
		return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody().getSubject();
	}

	public static boolean isTokenValid(String token, String userName) {
		return userName.equals(extractUserName(token)) && !isTokenExpired(token);
	}

	public static boolean isTokenExpired(String token) {
		Date exp = Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody().getExpiration();
		return exp.before(new Date());
	}

}
