package app.web.controllers;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import app.domain.SecuritySettingsService;
import app.persistence.entities.SystemActor;
import app.web.controllers.models.SystemActorReadModel;
import app.web.controllers.transformers.SystemActorTransformer;

@RestController
@RequestMapping("system-actors")
public class SystemActorController {
	
	@Autowired
	private SecuritySettingsService securitySettingsService;
	
	@Autowired
	private SystemActorTransformer systemActorTransformer;
	
	@RequestMapping(method = RequestMethod.GET)
	public ResponseEntity<ArrayList<SystemActorReadModel>> getSystemActorModels() {
		
		ArrayList<SystemActor> systemActors = securitySettingsService.getAllSystemActors();
		
		ArrayList<SystemActorReadModel> systemActorModels = systemActorTransformer.toModels(systemActors);		
		
		return new ResponseEntity<ArrayList<SystemActorReadModel>>(systemActorModels, HttpStatus.OK);
	}

}
