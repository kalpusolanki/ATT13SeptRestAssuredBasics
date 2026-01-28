package specbuilders;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class RequestAndResponseSpecBuilders {

	RequestSpecification requestSpecification;
	ResponseSpecification responseSpecfication;

	@BeforeClass
	public void initRequestAndResponseSpecBuilder() {
		// RequestSpecBuilder:

		RequestSpecBuilder requestSpecBuilder = new RequestSpecBuilder();

		requestSpecBuilder.setBaseUri("https://petstore.swagger.io");
		requestSpecBuilder.setBasePath("v2");
		requestSpecBuilder.addHeader("Content-Type", "application/json");
		requestSpecBuilder.log(LogDetail.ALL);
		requestSpecification = requestSpecBuilder.build();

		// ResponseSpecBuilder:

		ResponseSpecBuilder responseSpecBuilder = new ResponseSpecBuilder();

		responseSpecBuilder.expectStatusCode(200);
		responseSpecBuilder.expectContentType(ContentType.JSON);
		responseSpecBuilder.log(LogDetail.ALL);
		responseSpecfication = responseSpecBuilder.build();

	}

	@Test
	public void createUser() {

		given(requestSpecification)

//				.spec(requestSpecification)
				.body("{\r\n" + "  \"id\": 0,\r\n" + "  \"username\": \"userevening\",\r\n"
						+ "  \"firstName\": \"lastuser\",\r\n" + "  \"lastName\": \"smith\",\r\n"
						+ "  \"email\": \"last.smith@gmail.com\",\r\n" + "  \"password\": \"Test@1234\",\r\n"
						+ "  \"phone\": \"9876543431\",\r\n" + "  \"userStatus\": 0\r\n" + "}")

				.when()

				.post("user")

				.then()

				.spec(responseSpecfication)

				.extract()

				.response();

	}

}
