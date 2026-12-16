package app.web.controllers.web_validation_system;

import java.util.LinkedHashMap;

import org.springframework.stereotype.Component;

import app.web.controllers.models.UserCreateModel;

@Component
public class UserValidator extends WebValidator {
	
	public void validateUserCreateModel(UserCreateModel userCreateModel) {
		
		LinkedHashMap<String, String> errors = initializeModelValidation(userCreateModel);
		
		finalizeValidation(errors);
	}
	
}
