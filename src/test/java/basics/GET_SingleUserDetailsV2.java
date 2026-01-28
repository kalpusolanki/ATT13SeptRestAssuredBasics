package basics;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class GET_SingleUserDetailsV2 {
	@Test
	public void fetchUserInformation() {
		baseURI = "https://reqres.in";

		Response resp = given()

						.header("x-api-key", "reqres-free-v1")

						.when()

						.get("api/users/2");
		
		String strResp = resp.asPrettyString();

		System.out.println(strResp);

	}


}
