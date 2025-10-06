package com.hms.jwt;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Component
public class JwtUtility {
   
	private static final Long JWT_TOKEN_VALIDITY=5*60*60L;
    private static final String SECRET_KEY = "4ea959f6a7626858390053d154fa0fe0365d0c59d82aebc4e64"
    		+ "5add7deb33a2fdc78790d7ae3a665306984207ddb9b73ee0196a9d8354fcabde22b7cff1878aa";
    
	public String generateToken(UserDetails userDetails) {
		Map<String, Object> claims = new HashMap<>();
		CustomUserDetails user = (CustomUserDetails)userDetails;
		claims.put("id", user.getId());
		claims.put("email", user.getEmail());
		claims.put("role", user.getRole());
		claims.put("name", user.getName());
		return doGenerateToken(claims, user.getUsername());
	} 
	
	public String doGenerateToken(Map<String, Object> claims, String subject) {      //subject here basicly is email or username
		
		return Jwts.builder().setClaims(claims).setSubject(subject).setIssuedAt(new Date(System.currentTimeMillis()))
				             .setExpiration(new Date(System.currentTimeMillis()+JWT_TOKEN_VALIDITY*1000))
				             .signWith(SignatureAlgorithm.HS512,SECRET_KEY).compact();
	}
	
}
