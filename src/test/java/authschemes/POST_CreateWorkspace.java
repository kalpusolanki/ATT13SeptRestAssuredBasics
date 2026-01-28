package authschemes;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class POST_CreateWorkspace {
	
	@Test
	public void authenticateUser() {
		baseURI = "https://api.getpostman.com";

		given()

//				.header("X-API-Key", "")
				.header("Content-Type", "application/json")
				.body("{\r\n"
						+ "    \"workspace\": {\r\n"
						+ "        \"name\": \"ATT13SeptWorkspaceUsingRestAssured\",\r\n"
						+ "        \"type\": \"personal\",\r\n"
						+ "        \"description\": \"Workspace description\",\r\n"
						+ "        \"about\": \"This workspace is used to handle the create flow\"\r\n"
						+ "    }\r\n"
						+ "}")
				.log().all()

				.when()

				.post("/workspaces")

				.then()

				.log().all()

				.extract()

				.response();
	}


}
