package app.infrastructure.configurations.security;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.fasterxml.jackson.databind.ObjectMapper;

import app.domain.AuthenticationService;
import app.domain.AuthorizationService;
import app.domain.SecuritySettingsService;
import app.persistence.entities.SystemSecurityConfiguration;

@Configuration
@EnableWebSecurity
public class SecurityConfigurations extends WebSecurityConfigurerAdapter {
	
	@Autowired
	private AuthenticationService authenticationService;
	
	@Autowired
	private AuthorizationService authorizationService;
	
	@Autowired
	private SecuritySettingsService securitySettingsService;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private ObjectMapper objectMapper;
	
	@Override
    protected void configure(HttpSecurity http) 
    		throws Exception {
		
		SystemSecurityConfiguration systemSecurityConfiguration = securitySettingsService.getSystemSecurityConfiguration();
		
		ArrayList<String> unsecuredPaths = authorizationService.getUnsecuredPaths();
		unsecuredPaths.add(systemSecurityConfiguration.getAuthenticationPath());		
		String[] arrayOfUnsecuredPaths = unsecuredPaths.toArray(new String[unsecuredPaths.size()]);
		
		JwtAuthenticationFilter jwtAuthenticationFilter = 
				new JwtAuthenticationFilter(systemSecurityConfiguration, authenticationManager(), objectMapper);
		
        http.csrf().disable()
        	.authorizeRequests()        	
            .antMatchers(arrayOfUnsecuredPaths).permitAll()
            .anyRequest().authenticated()
            .and()
            .addFilter(jwtAuthenticationFilter)
            .exceptionHandling();
    }
	
	@Override
    public void configure(AuthenticationManagerBuilder authenticationManagerBuilder) 
    		throws Exception {
		
        authenticationManagerBuilder.userDetailsService(authenticationService)
                                    .passwordEncoder(passwordEncoder);
    }	
	
}
