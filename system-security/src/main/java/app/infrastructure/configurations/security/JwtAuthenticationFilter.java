package app.infrastructure.configurations.security;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;

import javax.crypto.SecretKey;
import javax.servlet.FilterChain;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.fasterxml.jackson.databind.ObjectMapper;

import app.persistence.entities.CustomGrantedAuthority;
import app.persistence.entities.SystemSecurityConfiguration;
import app.persistence.entities.User;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

public class JwtAuthenticationFilter extends UsernamePasswordAuthenticationFilter {
	
	private SystemSecurityConfiguration systemSecurityConfiguration;
	
	private ObjectMapper objectMapper;
		
	public JwtAuthenticationFilter(SystemSecurityConfiguration systemSecurityConfiguration, ObjectMapper objectMapper) {
    	
        this.systemSecurityConfiguration = systemSecurityConfiguration;
    	this.objectMapper = objectMapper;
    }

    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response) {
    	
    	Credentials credentials = null; 
    	try {
    		
    		InputStream inputStream = request.getInputStream();
			
			credentials = objectMapper.readValue(inputStream, Credentials.class);	
			
		} catch (IOException e) {}
    	
        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = 
    			new UsernamePasswordAuthenticationToken(credentials.getUsername(), credentials.getPassword()); 
    	return getAuthenticationManager().authenticate(usernamePasswordAuthenticationToken);
    }

    // Extracting the required screens (user's privileges) to be displayed to the user who is about to login
    @Override
    protected void successfulAuthentication(HttpServletRequest request, HttpServletResponse response, 
											FilterChain filterChain, Authentication authentication) {
    	
    	byte[] decodedJwtSecret = Decoders.BASE64.decode(systemSecurityConfiguration.getJwtSecret());    	
    	SecretKey signingKey = Keys.hmacShaKeyFor(decodedJwtSecret);    	
    	
    	User user = (User) authentication.getPrincipal();
    	
    	Date jwtIssuanceDate = new Date();
    	Date jwtExpirationDate = new Date(System.currentTimeMillis() + systemSecurityConfiguration.getJwtExpiration());
    	
    	Collection<? extends GrantedAuthority> authorities = user.getAuthorities();
    	Iterator<? extends GrantedAuthority> iterator = authorities.iterator();	
    	ArrayList<String> roles = new ArrayList<String>(); 
    	while (iterator.hasNext()) {					
			CustomGrantedAuthority currentElement = (CustomGrantedAuthority) iterator.next();		
			String role = currentElement.getAuthority();					
			roles.add(role);				
		}	    
               
        String token = Jwts.builder()
                        .signWith(signingKey)
                        .setHeaderParam("typ", "jwt")
                        .setIssuer(systemSecurityConfiguration.getAutomatedSystemName())
                        .setSubject(user.getUsername())
                        .setIssuedAt(jwtIssuanceDate)
                        .setExpiration(jwtExpirationDate)
                        .claim("rol", roles)
                        .compact();
        response.addHeader("Authorization", "Bearer " + token);
    }

    @Override
    protected void unsuccessfulAuthentication(HttpServletRequest request, HttpServletResponse response, 
    											AuthenticationException authenticationException) 
    				throws IOException {
    	
    	response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setStatus(HttpStatus.BAD_REQUEST.value());

        AuthenticationErrorMessage authenticationErrorMessage = new AuthenticationErrorMessage();
        authenticationErrorMessage.setError("Invalid credentials");
        
        PrintWriter writer = response.getWriter();
        writer.write(objectMapper.writeValueAsString(authenticationErrorMessage));
        writer.flush();
    }
    
}
