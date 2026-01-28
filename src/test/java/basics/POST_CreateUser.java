package basics;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class POST_CreateUser {
	String messageValue;
	@Test
	public void createUser()
	{
		baseURI = "https://petstore.swagger.io/v2";
		
	Response resp = given()
		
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
		.log().all()		
		.when()
		
		.post("user")
		
		.then()
		
		.extract()
		
		.response();
	
	String stringResponse= resp.asPrettyString();
	
	System.out.println(stringResponse);
	
	JsonPath jp = resp.jsonPath();
	
	 messageValue = jp.getString("message");
		
		System.out.println("Message value is :"+messageValue);
		
		
	}
	
	@Test
	public void getData()
	{
		baseURI = "https://petstore.swagger.io/v2";
		
	Response resp = given()
		
		.when()
		
		.get("user/userevening")
		
		.then()
		
		.extract()
		
		.response();
	
	
	String ss = resp.asPrettyString();
		
	System.out.println(ss);
	
	JsonPath jp = resp.jsonPath();
	
String receivedUsername	= jp.getString("username");

System.out.println(receivedUsername);

Assert.assertEquals(receivedUsername, "userevening");
	
long idValue = jp.getLong("id");

System.out.println("Id value is :"+idValue);


String stringFormatIdValue = String.valueOf(idValue);


Assert.assertEquals(stringFormatIdValue, messageValue);


	
	
	
	
	}
	
	

}
