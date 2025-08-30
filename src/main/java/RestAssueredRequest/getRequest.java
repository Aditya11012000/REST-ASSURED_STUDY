package RestAssueredRequest;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class getRequest {

public static void main(String[] args) {
	
	RestAssured.baseURI="https://api.restful-api.dev";
	
	String response = given().log().all().
	when().get("/objects")
	.then().extract().asString();

	System.out.println(response);
	JsonPath jp = new JsonPath(response);
	
	System.out.println(jp.getString("name[6]"));
	System.out.println(jp.getString("data[6]['Hard disk size']"));
}
}
