package app.persistence.repositories;

import java.util.ArrayList;

import javax.persistence.Tuple;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import lib.persistence.entities.UnsecuredPath;
import lib.persistence.repositories.BaseRepository;

@Repository
public class UnsecuredPathRepository extends BaseRepository<UnsecuredPath> {

	@Value("${spring.application.name}")
	private String applicationName;
	
	public ArrayList<Tuple> findAllByWebServiceName() {
		
		String webServiceNameParam = "webServiceNameParam";
		
		String dataQuery = "SELECT   unsecuredPath.path " +
				           "FROM     UnsecuredPath unsecuredPath " +
				           "WHERE    unsecuredPath.webService.name = :" + webServiceNameParam + " " +
				           "ORDER BY unsecuredPath.id ASC";

		ArrayList<Tuple> tuples = (ArrayList<Tuple>) entityManager.createQuery(dataQuery, Tuple.class)
																	.setParameter(webServiceNameParam, applicationName)
																	.getResultList();
		return tuples;
	}

}
