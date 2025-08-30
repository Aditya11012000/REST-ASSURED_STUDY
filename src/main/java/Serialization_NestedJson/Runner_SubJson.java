package Serialization_NestedJson;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Runner_SubJson {

	public static void main(String[] args) throws JsonProcessingException {
		Address ad = new Address();
		ad.setArea("Katraj");
		ad.setCity("Pune");
		ad.setState("Maharashtra");
		ad.setCountry("India");
		
		Main m = new Main();
		m.setCourse("Software Testing");
		m.setDuration("6 Months");
		m.setFees("48000/-");
		m.setAddress(ad);
		
		ObjectMapper ob = new ObjectMapper();
		String json = ob.writerWithDefaultPrettyPrinter().writeValueAsString(m);
		
		System.out.println(json);
	}

}
