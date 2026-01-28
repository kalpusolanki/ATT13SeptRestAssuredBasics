package authschemes;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class API_Key_GETAllWorkspaces {

	@Test
	public void authenticateUser() {
		baseURI = "https://api.getpostman.com";

		given()

//				.header("X-API-Key", "")

				.log().all()

				.when()

				.get("/workspaces")

				.then()

				.log().all()

				.extract()

				.response();
	}
}
