package app.infrastructure.configurations.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

import app.domain.AuthenticationService;
import app.domain.SecuritySettingsService;
import app.persistence.entities.SystemSecurityConfiguration;

@Configuration
@EnableWebSecurity
public class SecurityConfigurations extends WebSecurityConfigurerAdapter {
	
	@Autowired
    private SecuritySettingsService securitySettingsService;
	
	@Autowired
	private AuthenticationService authenticationService;
		
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Override
    protected void configure(HttpSecurity http) 
    		throws Exception {
				
		SystemSecurityConfiguration systemSecurityConfiguration = securitySettingsService.getSystemSecurityConfiguration();
		
		JwtAuthorizationFilter jwtAuthorizationFilter = new JwtAuthorizationFilter();
		jwtAuthorizationFilter.setSystemSecurityConfiguration(systemSecurityConfiguration);
		
        http.csrf().disable()
    		.authorizeRequests()
            .anyRequest().authenticated()
            .and()
            .addFilterAfter(jwtAuthorizationFilter, BasicAuthenticationFilter.class);
    }
	
	@Override
    public void configure(AuthenticationManagerBuilder authenticationManagerBuilder) 
    		throws Exception {
		
        authenticationManagerBuilder.userDetailsService(authenticationService)
                                    .passwordEncoder(passwordEncoder);
    }	
	
}
