package app.persistence.repositories;

import java.util.ArrayList;

import org.springframework.stereotype.Repository;

import app.persistence.entities.CustomGrantedAuthority;
import lib.persistence.repositories.BaseRepository;

@Repository
public class CustomGrantedAuthorityRepository extends BaseRepository<CustomGrantedAuthority> {
	
	public ArrayList<CustomGrantedAuthority> findAllBySystemActorId(int systemActorId) {
		
		String idParam = "idParam";
		
		String query = "SELECT customGrantedAuthority " + 
					   "FROM   CustomGrantedAuthority customGrantedAuthority " +
					   "WHERE  customGrantedAuthority.systemActor.id = :" + idParam;
	
		ArrayList<CustomGrantedAuthority> authorities = (ArrayList<CustomGrantedAuthority>) entityManager
																.createQuery(query, CustomGrantedAuthority.class)
																.setParameter(idParam, systemActorId)
																.getResultList();		
		return authorities;
	}

}
