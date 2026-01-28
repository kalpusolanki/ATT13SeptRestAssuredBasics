package sendingdataasjavaobject;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

import org.testng.annotations.Test;

public class SendingComplexJson {

	@Test
	public void sendingComplexJsonBody() {

		// array of integer which is the value of id
		List<Integer> arrayOfId = new ArrayList<Integer>();

		arrayOfId.add(5);
		arrayOfId.add(9);

		// Batter's json

		HashMap<String, Object> batterHashMap1 = new HashMap<String, Object>();

		batterHashMap1.put("id", "1001");
		batterHashMap1.put("type", "Regular");

		HashMap<String, Object> batterHashMap2 = new HashMap<String, Object>();

		batterHashMap2.put("id", arrayOfId);
		batterHashMap2.put("type", "Chocolate");

//		batter value as an array

		List<HashMap<String, Object>> batterArray = new ArrayList<HashMap<String, Object>>();

		batterArray.add(batterHashMap1);
		batterArray.add(batterHashMap2);

//		value of batters

		HashMap<String, List<HashMap<String, Object>>> battersHashMap = new HashMap<String, List<HashMap<String, Object>>>();

		battersHashMap.put("batter", batterArray);

//		Topping array elements

		HashMap<String, String> zerothIndex = new HashMap<String, String>();

		zerothIndex.put("id", "5001");
		zerothIndex.put("type", "None");

		HashMap<String, String> firstIndex = new HashMap<String, String>();

		firstIndex.put("id", "5002");
		firstIndex.put("type", "Glazed");

		HashMap<String, String> secondIndex = new HashMap<String, String>();

		secondIndex.put("id", "5005");
		secondIndex.put("type", "Sugar");
		
		List<HashMap<String, String>> toppingArray = new ArrayList<HashMap<String,String>>();
		
		
		toppingArray.add(zerothIndex);
		toppingArray.add(firstIndex);
		toppingArray.add(secondIndex);
		
		LinkedHashMap<String, Object> mainObject = new LinkedHashMap<String, Object>();
		
		mainObject.put("id", "0001");
		mainObject.put("type", "donut");
		mainObject.put("name", "Cake");
		mainObject.put("ppu", 0.55);
		mainObject.put("batters", battersHashMap);
		mainObject.put("topping", toppingArray);
		
		baseURI = "https://ec20aad3-feed-41d9-ade3-956884a287a8.mock.pstmn.io";
		
		given()
	
	.header("Content-Type", "application/json")
	
	.header("x-mock-match-request-body", "true")
	
	.body(mainObject)
	
	.log().all()
	
	.when()
	
	.post("complexjsonpost")
	
	.then()
	
	.log().all()
	
	.extract()
	
	.response();
		

	}

}
