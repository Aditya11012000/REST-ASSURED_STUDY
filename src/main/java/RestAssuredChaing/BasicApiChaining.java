package RestAssuredChaing;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
public class BasicApiChaining {

	public static void main(String[] args) {
		
          RestAssured.baseURI="https://api.restful-api.dev";
          
          String postResponse = given().log().all().header("Content-Type","application/json")
        .body("{\r\n"
                  		+ "   \"name\": \"Apple MacBook Pro 288\",\r\n"
                  		+ "   \"data\": {\r\n"
                  		+ "      \"year\": 2019,\r\n"
                  		+ "      \"price\": 1849.99,\r\n"
                  		+ "      \"CPU model\": \"Intel Core i12\",\r\n"
                  		+ "      \"Hard disk size\": \"1 TB\"\r\n"
                  		+ "   }\r\n"
                  		+ "}").when().post("/objects")
                  .then().log().all().extract().asString();
                  
                  
        		JsonPath js=new JsonPath(postResponse);
        		String productid=js.getString("id");
        		System.out.println("Id   =   "+productid);
        		
        		String getResponse = given().log().all().when().get("/objects/"+productid)
        		.then().extract().asString();
        		System.out.println("Validating response");
        		System.out.println(getResponse);
        		
	}
	}
