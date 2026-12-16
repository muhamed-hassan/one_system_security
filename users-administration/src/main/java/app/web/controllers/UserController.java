package app.web.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import app.domain.UserService;
import app.persistence.entities.User;
import app.web.controllers.models.UserCreateModel;
import app.web.controllers.transformers.UserTransformer;
import app.web.controllers.web_validation_system.UserValidator;

@RestController
@RequestMapping("users")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private UserValidator userValidator; 
	
	@Autowired
	private UserTransformer userTransformer;
	
	@RequestMapping(method = RequestMethod.POST)
	public ResponseEntity<Object> register(@RequestBody UserCreateModel userCreateModel) {
		
		userValidator.validateUserCreateModel(userCreateModel);
		
		User user = userTransformer.toEntity(userCreateModel);
		
		userService.register(userCreateModel.getSystemActorId(), user);		
				
		return new ResponseEntity<Object>(HttpStatus.CREATED);
	}

}
