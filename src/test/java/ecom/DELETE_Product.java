package ecom;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class DELETE_Product extends BaseData{

	
	@Test
	public void deleteProductFromPortal()
	{
			
		baseURI = "https://rahulshettyacademy.com/api/ecom";
		
	Response resp = given()
				
				.header("Authorization", tokenValue)

				.when()
				
				.delete("product/delete-product/"+prdId)
				
				.then()
				
				.extract()
				
				.response();
	
	String strResp = resp.asPrettyString();
	
	System.out.println(strResp);
	
	
		 
		 
		 
	}
}
