package basics;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import java.io.File;

import org.hamcrest.MatcherAssert;
import org.testng.annotations.Test;

import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;

public class SchemaValidationInRestAssured {
	
	@Test
	public void createUser()
	{
		
		// locate the file:
	String path =	System.getProperty("user.dir")+"\\src\\test\\resources\\CreateUserSchema.json";
		
	File file = new File(path);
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
		
		.log().all()
		
		.extract()
		
		.response();
	
	String strResp= resp.asPrettyString();
	
	System.out.println(strResp);
	
	MatcherAssert.assertThat(strResp, JsonSchemaValidator.matchesJsonSchema(file));
	
	
		
		
	}

}
