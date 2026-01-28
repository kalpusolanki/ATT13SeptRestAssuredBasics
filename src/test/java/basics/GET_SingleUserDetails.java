package basics;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class GET_SingleUserDetails {

	@Test
	public void fetchUserInformation() {
		RestAssured.baseURI = "https://reqres.in";

		RequestSpecification req = RestAssured.given();

		RequestSpecification reqq = req.header("x-api-key", "reqres-free-v1");

		RequestSpecification reqqq = reqq.when();

		Response resp = reqqq.get("api/users/2");

		System.out.println(resp);

		String strResp = resp.asPrettyString();

		System.out.println(strResp);

	}

}
