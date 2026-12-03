package app.web.transformers;

import java.util.LinkedHashSet;
import java.util.ArrayList;

import org.springframework.stereotype.Component;

import app.persistence.entities.SystemActor;
import app.web.models.SystemActorModel;

@Component
public class SystemActorTransformer {
	
	public LinkedHashSet<SystemActorModel> toSystemActorModels(ArrayList<SystemActor> systemActors) {
		
		LinkedHashSet<SystemActorModel> systemActorModels = new LinkedHashSet<SystemActorModel>();
		for (int cursor = 0; cursor < systemActors.size(); cursor++) {
			
			SystemActor currentElement = systemActors.get(cursor);
			
			SystemActorModel systemActorModel = new SystemActorModel();
			systemActorModel.setId(currentElement.getId());
			systemActorModel.setType(currentElement.getType());
		}
		
		return systemActorModels;
	}

}
