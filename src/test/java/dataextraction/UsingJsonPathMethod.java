package dataextraction;

import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class UsingJsonPathMethod {
	
	@Test
	public void getDataFromServer()
	{
		baseURI = "https://petstore.swagger.io/v2/";
		
Response resp = given()
		
		.when()
		
		.get("user/att13sep")
		
		.then()
		
		.extract()
		
		.response();

JsonPath jp = resp.jsonPath();

	String valueOfFirstName = jp.getString("firstName");
	
	System.out.println(valueOfFirstName);
	
	int userStatusValue = jp.getInt("userStatus");
	
	System.out.println(userStatusValue);
	
	long valueOfId = jp.getLong("id");
	
	System.out.println(valueOfId);
	
	
	
	


	}

}
