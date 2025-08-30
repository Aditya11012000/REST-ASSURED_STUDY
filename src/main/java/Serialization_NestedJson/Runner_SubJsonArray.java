package Serialization_NestedJson;

import java.util.ArrayList;

import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.core.JsonEncoding;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Runner_SubJsonArray {
public static void main(String[] args) throws JsonProcessingException {
	
	// Creating Sub Json
	Address ad = new Address();
	ad.setArea("Katraj");
	ad.setCity("Pune");
	ad.setState("Maharashtra");
	ad.setCountry("India");
	
	Trainer t = new Trainer();
	t.setTrainerId("ST-101");
	t.setName("Trainer1");
	t.setContact("2233445566");
	
	//Creating student array objects
  Student st1 = new Student();
  st1.setId(1);
  st1.setName("Test1");
  st1.setEducation("BE");
  st1.setPass_Out_Year("2020");
  
  Student st2 = new Student();
  st2.setId(2);
  st2.setName("Test2");
  st2.setEducation("B.Tech.");
  st2.setPass_Out_Year("2021");
  
  Student st3 = new Student();
  st3.setId(3);
  st3.setName("Test3");
  st3.setEducation("BSC");
  st3.setPass_Out_Year("2024");
	
  // Inserting array objects into student list
	ArrayList<Student> list = new ArrayList<Student>();
	list.add(st1);
	list.add(st2);
	list.add(st3);
	
	// Inserting values in Main json
	Main m = new Main();
	m.setTrainer(t);
	m.setCourse("Software Testing");
	m.setDuration("6 Months");
	m.setFees("48000/-");
	m.setStudent(list);
	m.setAddress(ad);
	
	
	ObjectMapper ob = new ObjectMapper();
    ob.setSerializationInclusion(Include.NON_NULL);
	String json = ob.writerWithDefaultPrettyPrinter().writeValueAsString(m);
	
	System.out.println(json);
}
}
