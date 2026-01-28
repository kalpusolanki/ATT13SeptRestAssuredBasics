package ecom;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class POST_PlaceOrder extends BaseData {
	
	
	@Test
	public void placeOrderRequest()
	{
		baseURI = "https://rahulshettyacademy.com/api/ecom";
		
Response response = given()
		
		.body("{\"orders\": [\r\n"
				+ "        {\r\n"
				+ "        \"country\": \"India\", \r\n"
				+ "        \"productOrderedId\" : \""+prdId+"\"\r\n"
				+ "        }\r\n"
				+ "    ]\r\n"
				+ "}")
		.header("Content-Type", "application/json")
		
		.header("Authorization", tokenValue)
		
		.when()
		
		.post("order/create-order")
		
		.then()
		
		.extract()
		
		.response();

	System.out.println(response.asPrettyString());
	
	
		
	}



}
