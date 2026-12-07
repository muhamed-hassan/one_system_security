package app.persistence.repositories;

import org.springframework.stereotype.Repository;

import app.persistence.entities.User;
import lib.persistence.repositories.BaseRepository;

@Repository
public class UserRepository extends BaseRepository<User> {
	
	public long getCountOfUsername(String username) {
		
		String countQuery = "SELECT COUNT(*) " + 
							"FROM   User user " +
							"WHERE  user.username LIKE :usernameParam";

		long totalElements = entityManager.createQuery(countQuery, Long.class)
											.setParameter("usernameParam", username + "%")
											.getSingleResult();		
		return totalElements;
	}

}
