package authschemes;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class API_Key_GETAllWorkspaces {

	@Test
	public void authenticateUser() {
		baseURI = "https://api.getpostman.com";

		given()

//				.header("X-API-Key", "PMAK-691b465061a472000157e6f1-97be09f2d156965207721917c5f3cb0a0c")

				.log().all()

				.when()

				.get("/workspaces")

				.then()

				.log().all()

				.extract()

				.response();
	}
}
