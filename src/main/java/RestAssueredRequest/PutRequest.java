package RestAssueredRequest;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;

import static io.restassured.RestAssured.*;
public class PutRequest {
public static void main(String[] args) {
	RestAssured.baseURI="https://api.restful-api.dev";

	Response response = given().log().all().header("Content-Type","application/json")
	.body("{\r\n"
			+ "   \"name\": \"Apple MacBook Pro 16\",\r\n"
			+ "   \"data\": {\r\n"
			+ "      \"year\": 2019,\r\n"
			+ "      \"price\": 2049.99,\r\n"
			+ "      \"CPU model\": \"Intel Core i9\",\r\n"
			+ "      \"Hard disk size\": \"1 TB\",\r\n"
			+ "      \"color\": \"silver\"\r\n"
			+ "   }\r\n"
			+ "}").when().put("objects/ff8081819782e69e019813231aa331d9");
	
	System.out.println(response.asString());
}
}
