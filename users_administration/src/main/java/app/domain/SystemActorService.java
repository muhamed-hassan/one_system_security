package app.domain;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import app.persistence.entities.SystemActor;
import app.persistence.repositories.SystemActorRepository;

@Service
public class SystemActorService {
	
	@Autowired
	private SystemActorRepository systemActorRepository;
	
	public ArrayList<SystemActor> getAll() {
		
		ArrayList<SystemActor> systemActors = systemActorRepository.findAll();		
		return systemActors;
	}

}
