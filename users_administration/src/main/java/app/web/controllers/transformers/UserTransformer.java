package app.web.controllers.transformers;

import org.springframework.stereotype.Component;

import app.persistence.entities.User;
import app.web.controllers.models.NewUserModel;

@Component
public class UserTransformer {
	
	public User toUserEntity(NewUserModel newUserModel) {
		
		User user = new User();		
		user.setName(newUserModel.getName());
		user.setPassword(newUserModel.getPassword());
		user.setEmail(newUserModel.getEmail());
		user.setMobile(newUserModel.getMobile());		
		
		return user;
	}

}
