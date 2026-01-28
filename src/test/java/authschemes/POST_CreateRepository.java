package authschemes;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class POST_CreateRepository {

	@Test
	public void createUser()
	{
		baseURI = "https://api.github.com";
		
	Response resp = given()
		
		.header("Accept", "application/vnd.github+json")
		
//		.header("Authorization", "Bearer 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")
		
		.header("X-GitHub-Api-Version", "2022-11-28")
		
		.body("{\r\n"
				+ "    \"name\": \"restassured_api_repo\",\r\n"
				+ "    \"description\": \"This is your first repo!\",\r\n"
				+ "    \"homepage\": \"https://github.com\",\r\n"
				+ "    \"private\": true,\r\n"
				+ "    \"is_template\": false\r\n"
				+ "}")
		
		.log().all()
		
		.when()
		
		.post("/user/repos")

		
		.then()
		
		.log().all()
		
		.extract()
		
		.response();
	
	
		
		
	}
	
}
