package app.infrastructure.configurations.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.password.PasswordEncoder;

import app.domain.AuthenticationService;
import app.domain.SecuritySettingsService;
import app.persistence.entities.SystemSecurityConfiguration;

@Configuration
@EnableWebSecurity
public class SecurityConfigurations extends WebSecurityConfigurerAdapter {
	
	@Autowired
	private AuthenticationService authenticationService;
	
	@Autowired
	private SecuritySettingsService securitySettingsService;
	
	@Autowired
	private AuthenticationResponseHandler authenticationResponseHandler;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Override
    protected void configure(HttpSecurity http) 
    		throws Exception {
		
		SystemSecurityConfiguration systemSecurityConfiguration = securitySettingsService.getSystemSecurityConfiguration();
		
		JwtAuthenticationFilter jwtAuthenticationFilter = 
				new JwtAuthenticationFilter(systemSecurityConfiguration, authenticationManager(), authenticationResponseHandler);
		
		// TODO: extract the excluded paths from security into db
        http.csrf().disable()
        	.authorizeRequests()
            .antMatchers(systemSecurityConfiguration.getAuthenticationPath(), "/system-actors", "/users").permitAll()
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
