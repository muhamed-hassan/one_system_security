package app.web.controllers.validators;

import java.util.LinkedHashMap;

import org.springframework.stereotype.Component;

import app.web.controllers.models.UserCreateModel;
import lib.web.controllers.validators.WebValidator;

@Component
public class UserValidator extends WebValidator {
	
	public void validate(UserCreateModel userCreateModel) {
		
		LinkedHashMap<String, String> errors = initializeModelValidation(userCreateModel);
		
		finalizeValidation(errors);
	}
	
}
