package authschemes;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class DigestAuth {
	
	@Test
	public void digestAuthentication()
	{
		baseURI = "https://postman-echo.com";
		
			given()
			
			.auth()
			
			.digest("postman", "password")
			
			.log().all()
			
			.when()
			
			.get("digest-auth")	
			
			.then()
			
			.log().all()
			
			.extract()
			
			.response();
	}

}
