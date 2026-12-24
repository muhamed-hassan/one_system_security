package app.domain;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import app.persistence.entities.SystemSecurityConfiguration;
import app.persistence.repositories.SystemSecurityConfigurationRepository;

@Service
public class SecuritySettingsService {

	@Autowired
	private SystemSecurityConfigurationRepository systemSecurityConfigurationRepository;
	
	public SystemSecurityConfiguration getSystemSecurityConfiguration() {
		
		SystemSecurityConfiguration systemSecurityConfiguration = systemSecurityConfigurationRepository.findById(1);		
		return systemSecurityConfiguration;
	}
	
}
