package com.hms.GatewayMS.filter;

import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;

@Component
public class TokenFilter extends AbstractGatewayFilterFactory<TokenFilter.Config> {
	   private static final String SECRET_KEY = "4ea959f6a7626858390053d154fa0fe0365d0c59d82aebc4e64"
	    		+ "5add7deb33a2fdc78790d7ae3a665306984207ddb9b73ee0196a9d8354fcabde22b7cff1878aa";
	    
	public TokenFilter () {
		super(Config.class);
	}
	
	   
	@Override
	public GatewayFilter apply(Config config) {
		// TODO Auto-generated method stub
		return(exchange, chain)->{
			String path = exchange.getRequest().getPath().toString();
			System.out.println("TokenFilter triggered for path: " + path);
            if(path.contains("/user/login")||path.contains("/user/register")) {
            	return chain.filter(exchange.mutate().request(r->r.header("X-Secrect-Key","SECRECT")).build());
            }
			HttpHeaders header = exchange.getRequest().getHeaders();
			if(!header.containsKey(HttpHeaders.AUTHORIZATION)) {
				throw new RuntimeException("Authorization header is missing");
			}
			String authHeader = header.getFirst(HttpHeaders.AUTHORIZATION);
			if(authHeader==null || !authHeader.startsWith("Bearer")){
				throw new  RuntimeException("Authorization header is invalid");
			}
			String token = authHeader.substring(7);
			try {
				 Claims  claims = Jwts.parser().setSigningKey(SECRET_KEY).parseClaimsJws(token).getBody();
				 exchange= exchange.mutate().request(r->r.header("X-Secrect-Key","SECRECT")).build();
			}catch (Exception e) {
				throw new RuntimeException("Token is Invalid");
			}
			return chain.filter(exchange);
		};
	}
       
	public static class Config{
		
	}
}
