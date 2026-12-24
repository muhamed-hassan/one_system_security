package app.web.controllers.transformers;

import org.springframework.stereotype.Component;

import app.persistence.entities.User;
import app.web.controllers.models.UserCreateModel;

@Component
public class UserTransformer extends WebTransformer<User, UserCreateModel> {
	
	public User toEntity(UserCreateModel userCreateModel) {
		
		User user = super.toEntity(userCreateModel);	
		user.setName(userCreateModel.getName());
		user.setPassword(userCreateModel.getPassword());
		user.setEmail(userCreateModel.getEmail());
		user.setMobile(userCreateModel.getMobile());				
		return user;
	}

}
