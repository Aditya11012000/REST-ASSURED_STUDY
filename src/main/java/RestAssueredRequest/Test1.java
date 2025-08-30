package RestAssueredRequest;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;

import static io.restassured.RestAssured.*;

public class Test1 {
	
public static void main(String[] args) {

	RestAssured.baseURI="https://api.restful-api.dev";
	
	Response response = given().log().all().when().get("/objects");
	
//	Response response = given().log().all().header("Content-Type","application/json")
//			.body("{\r\n"
//			+ "   \"name\": \"Apple MacBook Pro 15\",\r\n"
//			+ "   \"data\": {\r\n"
//			+ "      \"year\": 2021,\r\n"
//			+ "      \"price\": 1849.99,\r\n"
//			+ "      \"CPU model\": \"AMD i10\",\r\n"
//			+ "      \"Hard disk size\": \"1.5 TB\"\r\n"
//			+ "   }\r\n"
//			+ "}").when().post("/objects");
//	
	System.out.println(response.asString());
	
}
}
