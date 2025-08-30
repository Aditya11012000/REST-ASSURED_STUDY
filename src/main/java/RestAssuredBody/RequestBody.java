package RestAssuredBody;

public class RequestBody {
	
	public static String restfulApi = "https://api.restful-api.dev";

	public static String postBody(String name, String year) {
		String body ="{\r\n"
				+ "   \"name\": \""+name+"\",\r\n"
				+ "   \"data\": {\r\n"
				+ "      \"year\": "+year+",\r\n"
				+ "      \"price\": 1849.99,\r\n"
				+ "      \"CPU model\": \"Intel Core j9\",\r\n"
				+ "      \"Hard disk size\": \"1 TB\"\r\n"
				+ "   }\r\n"
				+ "}";
		return body;
	}

}
