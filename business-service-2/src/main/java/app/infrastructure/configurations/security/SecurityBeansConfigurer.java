package app.infrastructure.configurations.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import app.domain.SecuritySettingsService;
import app.persistence.entities.SystemSecurityConfiguration;

@Configuration
public class SecurityBeansConfigurer {

	@Autowired
	private SecuritySettingsService securitySettingsService;
	
	@Bean
    public PasswordEncoder passwordEncoderBean() {

		BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder(); 
        return bCryptPasswordEncoder;
    }
	 
	@Bean
    public SystemSecurityConfiguration systemSecurityConfigurationBean() {
		
		SystemSecurityConfiguration systemSecurityConfiguration = securitySettingsService.getSystemSecurityConfiguration();
		return systemSecurityConfiguration;
	}
	
}
