package serializationanddeserialization;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import pojo.CreateUserRequestBody;
import pojo.CreateUserResponseBody;

public class CreateUset {

	@Test
	public void creationOfUser() {

		CreateUserRequestBody obj = new CreateUserRequestBody();

		
		obj.setUsername("serializationuser");
		obj.setFirstName("Alex");
		obj.setLastName("Wilson");
		obj.setEmail("alex.wilson@abc.com");
		obj.setPassword("Test@1234");
		obj.setPhone("9876543210");
		obj.setUserStatus(0);

		baseURI = "https://petstore.swagger.io/v2";

		CreateUserResponseBody responseObject = given()

				.header("Content-Type", "application/json")

				.body(obj)

				.log().all()

				.when()

				.post("user")

				.then()

				.log().all()

				.extract()

				.response().as(CreateUserResponseBody.class);// deserialization

		String messageValue = responseObject.getMessage();

		System.out.println(messageValue);

	}

}
