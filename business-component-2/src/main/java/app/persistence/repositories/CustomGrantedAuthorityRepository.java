package app.persistence.repositories;

import java.util.ArrayList;

import org.springframework.stereotype.Repository;

import app.persistence.entities.CustomGrantedAuthority;

@Repository
public class CustomGrantedAuthorityRepository extends BaseRepository {
	
	public ArrayList<CustomGrantedAuthority> findAll(int systemActorId) {
		
		String query = "SELECT customGrantedAuthority " + 
					   "FROM   CustomGrantedAuthority customGrantedAuthority " +
					   "WHERE  customGrantedAuthority.systemActor.id = :idParam";
	
		ArrayList<CustomGrantedAuthority> authorities = (ArrayList<CustomGrantedAuthority>) entityManager
																.createQuery(query, CustomGrantedAuthority.class)
																.setParameter("idParam", systemActorId)
																.getResultList();
		
		return authorities;
	}

}
