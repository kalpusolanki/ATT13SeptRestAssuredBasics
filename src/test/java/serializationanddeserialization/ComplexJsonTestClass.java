package serializationanddeserialization;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import java.util.List;

import org.testng.annotations.Test;

import pojoforcomplex.Batter;
import pojoforcomplex.Batters;
import pojoforcomplex.ComplexJsonRequestBody;
import pojoforcomplex.ResponseBodyComplexJson;
import pojoforcomplex.Topping;

public class ComplexJsonTestClass {
	
	
	@Test
	public void sendingComplexJson()
	{
		ComplexJsonRequestBody mainObj = new ComplexJsonRequestBody();
		
		mainObj.setId("0001");
		mainObj.setType("donut");
		mainObj.setName("Cake");
		mainObj.setPpu(0.55);
		Batters battersObject = mainObj.getBatters();
		
		List<Batter> listOfBatter = battersObject.getBatter();
		
		
		Batter ele1 = new Batter();
		
		ele1.setId("1001");
		ele1.setType("Regular");
		
		Batter ele2 = new Batter();
		
		Integer[] ele = new Integer[2];
		
		ele[0] = 5;
		ele[1] = 9;
		
		ele2.setId(ele);
		ele2.setType("Chocolate");
		
		listOfBatter.add(ele1);
		listOfBatter.add(ele2);
		
		
		Topping top0 = new Topping();
		top0.setId("5001");
		top0.setType("None");
		
		Topping top1 = new Topping();
		top1.setId("5002");
		top1.setType("Glazed");
		
		Topping top2 = new Topping();
		top2.setId("5005");
		top2.setType("Sugar");
		
		List<Topping> listOfTopping = mainObj.getTopping();
		
		listOfTopping.add(top0);
		listOfTopping.add(top1);
		listOfTopping.add(top2);
		
baseURI = "https://ec20aad3-feed-41d9-ade3-956884a287a8.mock.pstmn.io";
		
ResponseBodyComplexJson responseObject = given()
	
	.header("Content-Type", "application/json")
	
	.header("x-mock-match-request-body", "true")
	
	.body(mainObj)
	
	.log().all()
	
	.when()
	
	.post("complexjsonpost")
	
	.then()
	
	.log().all()
	
	.extract()
	
	.response().as(ResponseBodyComplexJson.class);
		

		
	String	messageValue = responseObject.getMessage();
		
	
	System.out.println(messageValue);
		
		
		
		
	}

}
