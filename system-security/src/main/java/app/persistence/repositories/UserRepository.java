package app.persistence.repositories;

import javax.persistence.NoResultException;

import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Repository;

import app.persistence.entities.User;
import lib.persistence.repositories.BaseRepository;

@Repository
public class UserRepository extends BaseRepository<User> {
	
	public long getCountOfUsername(String username) {
		
		String usernameParam = "usernameParam";
		
		String countQuery = "SELECT COUNT(*) " + 
							"FROM   User user " +
							"WHERE  user.username LIKE :" + usernameParam;

		long totalElements = entityManager.createQuery(countQuery, Long.class)
											.setParameter(usernameParam, username + "%")
											.getSingleResult();		
		return totalElements;
	}

	public User findByUsername(String username) {
		
		String usernameParam = "usernameParam";
		
		String query = "SELECT user " + 
					   "FROM   User user " +
					   "WHERE  user.username = :" + usernameParam;
	
		User user;
		try {
			
			user = entityManager.createQuery(query, User.class)
								.setParameter(usernameParam, username)
								.getSingleResult();
			
		} catch (NoResultException e) {
			throw new UsernameNotFoundException("The user with username " + username + " does not exist");
		}
		
		return user;
	}

}
