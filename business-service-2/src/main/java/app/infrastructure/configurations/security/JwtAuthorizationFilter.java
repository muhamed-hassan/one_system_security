package app.infrastructure.configurations.security;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;

import javax.crypto.SecretKey;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import com.fasterxml.jackson.databind.ObjectMapper;

import app.persistence.entities.SystemSecurityConfiguration;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureException;

public class JwtAuthorizationFilter extends OncePerRequestFilter {
		
	private SystemSecurityConfiguration systemSecurityConfiguration;
    
	private ObjectMapper objectMapper;
	
	public JwtAuthorizationFilter(SystemSecurityConfiguration systemSecurityConfiguration, ObjectMapper objectMapper) {
		this.systemSecurityConfiguration = systemSecurityConfiguration;
		this.objectMapper = objectMapper;
	}
    
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
				
		String authorizationHeaderValue = request.getHeader("Authorization");
		if (authorizationHeaderValue != null && 
				!authorizationHeaderValue.trim().isEmpty() && 
				authorizationHeaderValue.startsWith("Bearer ")) {
        	
			byte[] decodedJwtSecret = Decoders.BASE64.decode(systemSecurityConfiguration.getJwtSecret());    	
	    	SecretKey signingKey = Keys.hmacShaKeyFor(decodedJwtSecret);
	    	
        	String token = authorizationHeaderValue.replace("Bearer ", "");

        	Jws<Claims> parsedToken = null;
        	try {
        		
        		parsedToken = Jwts.parserBuilder()
			                        .setSigningKey(signingKey)
			                        .build()
			                        .parseClaimsJws(token);
        		
        	} catch (ExpiredJwtException | UnsupportedJwtException | MalformedJwtException | SignatureException e) {

        		response.setContentType(MediaType.APPLICATION_JSON_VALUE);
                response.setStatus(HttpStatus.BAD_REQUEST.value());
                
                AuthorizationErrorMessage authenticationErrorMessage = new AuthorizationErrorMessage();
                authenticationErrorMessage.setError(e.getMessage());
                
                PrintWriter writer = response.getWriter();
                writer.write(objectMapper.writeValueAsString(authenticationErrorMessage));
                writer.flush();
                
                return;
			}
            
            String username = parsedToken.getBody().getSubject();         
            ArrayList<String> roles = (ArrayList<String>) parsedToken.getBody().get("rol");
            
            ArrayList<SimpleGrantedAuthority> authorities = new ArrayList<SimpleGrantedAuthority>();
            Iterator<String> iterator = roles.iterator();	
            while (iterator.hasNext()) {					
            	String currentElement = iterator.next();					
            	SimpleGrantedAuthority authority = new SimpleGrantedAuthority(currentElement);					
            	authorities.add(authority);
			}
                        
            UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = 
            		new UsernamePasswordAuthenticationToken(username, null, authorities);
            SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
        }
        
        filterChain.doFilter(request, response);
	}

}
