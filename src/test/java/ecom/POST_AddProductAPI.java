package ecom;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class POST_AddProductAPI extends BaseData {
	
	@Test
	public void addProductToAccount()
	{
		String pathOfFile = System.getProperty("user.dir")+"\\formal_jeans.png";
		
		File file = new File(pathOfFile);
		
		baseURI = "https://rahulshettyacademy.com/api/ecom";
		
	Response resp = given()
				
				.param("productName", "Formal Jeans")
				
				.param("productAddedBy", user_id)
				
				.param("productCategory", "fashion")
				
				.param("productSubCategory", "trouser")
				
				.param("productPrice", "2500")
				
				.param("productDescription", "Denim")
				
				.param("productFor", "women")
				
				.multiPart("productImage", file )
				
				.header("Authorization", tokenValue)

				.when()
				
				.post("product/add-product")
				
				.then()
				
				.extract()
				
				.response();
	
	String strResp = resp.asPrettyString();
	
	System.out.println(strResp);
	
	
	JsonPath jp = resp.jsonPath();
	
	 prdId = jp.getString("productId");
		 
		 
		 
	}

}
