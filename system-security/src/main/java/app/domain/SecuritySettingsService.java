package app.domain;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import app.persistence.entities.SystemActor;
import app.persistence.entities.SystemSecurityConfiguration;
import app.persistence.repositories.SystemActorRepository;
import app.persistence.repositories.SystemSecurityConfigurationRepository;

@Service
public class SecuritySettingsService {

	@Autowired
	private SystemActorRepository systemActorRepository;
	
	@Autowired
	private SystemSecurityConfigurationRepository systemSecurityConfigurationRepository;
	
	public ArrayList<SystemActor> getAllSystemActors() {
		
		ArrayList<SystemActor> systemActors = systemActorRepository.findAll();		
		return systemActors;
	}
	
	public SystemSecurityConfiguration getSystemSecurityConfiguration() {
		
		SystemSecurityConfiguration systemSecurityConfiguration = systemSecurityConfigurationRepository.findById(1);		
		return systemSecurityConfiguration;
	}
	
}
