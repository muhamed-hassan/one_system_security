package app.web.controllers.transformers;

import org.springframework.stereotype.Component;

import app.persistence.entities.User;
import app.web.controllers.models.UserCreateModel;

@Component
public class UserTransformer extends WebTransformer<User, UserCreateModel> {
	
	public User toEntity(UserCreateModel newUserModel) {
		
		User user = new User();		
		user.setName(newUserModel.getName());
		user.setPassword(newUserModel.getPassword());
		user.setEmail(newUserModel.getEmail());
		user.setMobile(newUserModel.getMobile());		
		
		return user;
	}

}
