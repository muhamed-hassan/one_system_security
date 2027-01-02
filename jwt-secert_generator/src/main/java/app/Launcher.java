package app;

import javax.crypto.SecretKey;

import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Encoders;
import io.jsonwebtoken.security.Keys;

public class Launcher {
	
    public static void main( String[] args ) {
    	
    	generateJwtSecret();
    }
    
    // The generated secret will be stored in db
    public static void generateJwtSecret() {
    	
    	// Generates a cryptographically strong 256-bit key for HS256
        SecretKey secretKey = Keys.secretKeyFor(SignatureAlgorithm.HS256);
        
        // Encodes the key to a Base64 string for safe storage
        String jwtSecret = Encoders.BASE64.encode(secretKey.getEncoded());
        
        System.out.println("JWT_SECRET=" + jwtSecret);
    }
   
}
