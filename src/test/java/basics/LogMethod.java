package basics;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class LogMethod {
	
	@Test
	public void createUser()
	{
		baseURI = "https://petstore.swagger.io/v2";
		
		given()
		
		.header("Content-Type", "application/json")
		
		.body("{\r\n"
				+ "  \"id\": 0,\r\n"
				+ "  \"username\": \"userevening\",\r\n"
				+ "  \"firstName\": \"lastuser\",\r\n"
				+ "  \"lastName\": \"smith\",\r\n"
				+ "  \"email\": \"last.smith@gmail.com\",\r\n"
				+ "  \"password\": \"Test@1234\",\r\n"
				+ "  \"phone\": \"9876543431\",\r\n"
				+ "  \"userStatus\": 0\r\n"
				+ "}")
		
		.log().ifValidationFails()

		
		.when()
		
		.get("user")
		
		.then()
		
		.log().ifError()		
		
		.extract()
		
		.response();
		
		
	}

}
