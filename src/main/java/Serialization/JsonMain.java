package Serialization;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonMain {

	public static void main(String[] args) throws JsonProcessingException {
		POJO p = new POJO();
		
		p.setCourse("Software Testing");
		p.setDuration("6 Months");
		p.setFees("42000/-");
		
       ObjectMapper map = new ObjectMapper();
       String json = map.writerWithDefaultPrettyPrinter().writeValueAsString(p);
System.out.println(json);
	}

}
