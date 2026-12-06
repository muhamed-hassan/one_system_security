package app.web.controllers.validators;

import java.util.LinkedHashMap;

import org.springframework.stereotype.Component;

import app.web.controllers.models.UserCreateModel;

@Component
public class UserValidator extends WebValidator {
	
	public void validateNewUserModel(UserCreateModel newUserModel) {
		
		LinkedHashMap<String, String> errors = initializeModelValidation(newUserModel);
		
		finalizeValidation(errors);
	}
	
}
