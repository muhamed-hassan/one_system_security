package app.domain;

import java.util.ArrayList;

import javax.persistence.Tuple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import app.persistence.repositories.UnsecuredPathRepository;

@Service
public class AuthorizationService {
	
	@Autowired
	private UnsecuredPathRepository unsecuredPathRepository;
	
	public ArrayList<String> getUnsecuredPaths() {
		
		ArrayList<Tuple> tuples = unsecuredPathRepository.findAllByWebServiceName();
		
		ArrayList<String> unsecuredPaths = new ArrayList<String>();
		for (int cursor = 0; cursor < tuples.size(); cursor++) {
			
			Tuple tuple = tuples.get(cursor);
			unsecuredPaths.add(tuple.get(0, String.class));
		}
		
		return unsecuredPaths;
	}

}
