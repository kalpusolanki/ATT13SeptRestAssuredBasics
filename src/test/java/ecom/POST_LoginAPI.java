package ecom;

import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class POST_LoginAPI extends BaseData
{
	
	@Test
	public void loginToApplication()
	{
		baseURI = "https://rahulshettyacademy.com/api/ecom";
		
Response response = given()
		
		.body("{\r\n"
				+ "    \"userEmail\": \"att13sepevening@gmail.com\",\r\n"
				+ "    \"userPassword\": \"Test@1234\"\r\n"
				+ "}")
		.header("Content-Type", "application/json")
		
		.when()
		
		.post("auth/login")
		
		.then()
		
		.extract()
		
		.response();

	System.out.println(response.asPrettyString());
	
	JsonPath jp = response.jsonPath();
	
	 tokenValue = jp.getString("token");
	
	System.out.println(tokenValue);
	
	 user_id = jp.getString("userId");
	
	System.out.println("user id value is :"+user_id);
		
		
	}

}
