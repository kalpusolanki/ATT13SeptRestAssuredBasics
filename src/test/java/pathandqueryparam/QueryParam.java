package pathandqueryparam;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import java.util.HashMap;
import java.util.LinkedHashMap;

import org.testng.annotations.Test;

import pojo.GetListOfUsersRequestBody;

public class QueryParam {
	
	@Test
	public void getUsersList() {
		
		LinkedHashMap<String, String> qp = new LinkedHashMap<String, String>();
		qp.put("page", "2");
		qp.put("line", "4");
		qp.put("word", "6");
		
		baseURI = "https://reqres.in";

				given()

				.header("x-api-key", "reqres-free-v1")
				
//				.queryParam("page", "2")
//				
//				.queryParam("line", "4")
				
				
//				.queryParams("page", "2", "line", "4", "word", "6")
				
				.queryParams(qp)

				.log().all()

				.when()

				.get("/api/users")

				.then()

				.log().all()

				.extract()
				
				.response();

	}
}
