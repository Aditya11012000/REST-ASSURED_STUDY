package RestAssueredRequest;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import static io.restassured.RestAssured.*;
import org.testng.Assert;
import org.testng.Reporter;
import RestAssuredBody.RequestBody;

public class PostRequestParameterized {

	public static void main(String[] args) {
		
		RestAssured.baseURI= RequestBody.restfulApi;
		
		String postResponse = given().log().all().header("Content-Type","application/json").
				body(RequestBody.postBody("Samsung Galaxy 10 Pro", "2019"))
		.when().post("/objects")
		.then().extract().asString();
		
		System.out.println(postResponse);
		
		JsonPath jp = new JsonPath(postResponse);
		
		System.out.println("Model name : "+ jp.getString("name"));
		System.out.println("Price : "+ jp.getString("data.price"));
		System.out.println("CPU model : "+ jp.getString("data['CPU model']"));
		System.out.println("Hard disk size : "+ jp.getString("data['Hard disk size']"));
		System.out.println("==========Validation==========");
		Assert.assertEquals("Samsung Galaxy 10 Pro", jp.getString("name"),"Name is not matching.");
		Reporter.log("Name has matched.",true);
	}

}
