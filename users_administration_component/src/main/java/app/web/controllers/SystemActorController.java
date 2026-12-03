package app.web.controllers;

import java.util.ArrayList;
import java.util.LinkedHashSet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import app.domain.SystemActorService;
import app.persistence.entities.SystemActor;
import app.web.models.SystemActorModel;
import app.web.transformers.SystemActorTransformer;

@RestController
@RequestMapping("system-actor")
public class SystemActorController {
	
	@Autowired
	private SystemActorService systemActorService;
	
	@Autowired
	private SystemActorTransformer systemActorTransformer;
	
	@RequestMapping(method = RequestMethod.GET)
	public ResponseEntity<LinkedHashSet<SystemActorModel>> getSystemActorModels() {
		
		ArrayList<SystemActor> systemActors = systemActorService.getAll();
		
		LinkedHashSet<SystemActorModel> systemActorModels = systemActorTransformer.toSystemActorModels(systemActors);		
		
		return new ResponseEntity<LinkedHashSet<SystemActorModel>>(systemActorModels, HttpStatus.OK);
	}

}
