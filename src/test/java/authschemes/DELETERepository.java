package authschemes;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class DELETERepository {

	@Test
	public void createUser()
	{
		baseURI = "https://api.github.com";
		
		given()
		
		.header("Accept", "application/vnd.github+json")
		
//		.header("Authorization", "Bearer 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")
		
		.header("X-GitHub-Api-Version", "2022-11-28")
		
		.pathParam("ownername", "gouravjawale100")

		.pathParam("repository", "restassured_api_repo")
		
		.log().all()
		
		.when()
		
		.delete("/repos/{ownername}/{repository}")
		
		.then()
		
		.log().all()
		
		.extract()
		
		.response();
	
	
		
		
	}
}
