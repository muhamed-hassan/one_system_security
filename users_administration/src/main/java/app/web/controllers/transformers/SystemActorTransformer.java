package app.web.controllers.transformers;

import java.util.ArrayList;

import org.springframework.stereotype.Component;

import app.persistence.entities.SystemActor;
import app.web.controllers.models.SystemActorModel;

@Component
public class SystemActorTransformer {
	
	public ArrayList<SystemActorModel> toSystemActorModels(ArrayList<SystemActor> systemActors) {
		
		ArrayList<SystemActorModel> systemActorModels = new ArrayList<SystemActorModel>();
		for (int cursor = 0; cursor < systemActors.size(); cursor++) {
			
			SystemActor currentElement = systemActors.get(cursor);
			
			SystemActorModel systemActorModel = new SystemActorModel();
			systemActorModel.setId(currentElement.getId());
			systemActorModel.setType(currentElement.getType());
			
			systemActorModels.add(systemActorModel);
		}
		
		return systemActorModels;
	}

}
